(() => {
	// Detectar modo test/headless y desactivar animaciones
	const isHeadless = navigator.webdriver === true || window.matchMedia('(max-width: 1px)').matches;
	if (isHeadless) {
		document.documentElement.classList.add('test-mode');
	}

	const menu = document.getElementById('btn-menu');
	const nav = document.getElementById('nav-principal');
	const enlacesMenu = nav ? Array.from(nav.querySelectorAll('a')) : [];

	const establecerMenu = (abierto, devolverFoco = false) => {
		if (!menu || !nav) {
			return;
		}
		menu.setAttribute('aria-expanded', String(abierto));
		menu.setAttribute('aria-label', abierto ? 'Cerrar menú de navegación' : 'Abrir menú de navegación');
		nav.classList.toggle('nav-abierta', abierto);
		document.body.classList.toggle('menu-abierto', abierto);
		if (abierto) {
			enlacesMenu[0]?.focus({ preventScroll: true });
		}
		else if (devolverFoco) {
			menu.focus({ preventScroll: true });
		}
	};

	const cerrarMenu = (devolverFoco = false) => establecerMenu(false, devolverFoco);

	if (menu && nav) {
		menu.addEventListener('click', (evento) => {
			evento.stopPropagation();
			const abierto = menu.getAttribute('aria-expanded') === 'true';
			establecerMenu(!abierto);
		});

		nav.addEventListener('click', (evento) => {
			if (evento.target.closest('a')) {
				cerrarMenu();
			}
		});

		document.addEventListener('click', (evento) => {
			if (menu.getAttribute('aria-expanded') === 'true'
				&& !nav.contains(evento.target) && !menu.contains(evento.target)) {
				cerrarMenu();
			}
		});

		document.addEventListener('keydown', (evento) => {
			if (evento.key === 'Escape' && menu.getAttribute('aria-expanded') === 'true') {
				evento.preventDefault();
				cerrarMenu(true);
				return;
			}
			if (evento.key === 'Tab' && menu.getAttribute('aria-expanded') === 'true') {
				const enfocables = [menu, ...enlacesMenu].filter((elemento) => elemento.offsetParent !== null);
				if (enfocables.length === 0) {
					return;
				}
				const primero = enfocables[0];
				const ultimo = enfocables[enfocables.length - 1];
				if (evento.shiftKey && document.activeElement === primero) {
					evento.preventDefault();
					ultimo.focus();
				}
				else if (!evento.shiftKey && document.activeElement === ultimo) {
					evento.preventDefault();
					primero.focus();
				}
			}
		});

		window.addEventListener('resize', () => {
			if (window.innerWidth > 1100) {
				cerrarMenu();
			}
		});
	}

	const compartir = document.getElementById('btn-compartir');
	if (compartir) {
		const textoOriginal = compartir.textContent;
		const estado = document.getElementById('estado-compartir');
		let temporizador;

		const anunciar = (mensaje, textoBoton) => {
			if (estado) {
				estado.textContent = mensaje;
			}
			compartir.textContent = textoBoton;
			window.clearTimeout(temporizador);
			temporizador = window.setTimeout(() => {
				compartir.textContent = textoOriginal;
				if (estado) {
					estado.textContent = '';
				}
			}, 2600);
		};

		const copiarConSeleccion = (enlace) => {
			const area = document.createElement('textarea');
			area.value = enlace;
			area.setAttribute('readonly', '');
			area.style.position = 'fixed';
			area.style.opacity = '0';
			area.style.pointerEvents = 'none';
			document.body.appendChild(area);
			area.select();
			area.setSelectionRange(0, area.value.length);
			let copiado = false;
			try {
				copiado = document.execCommand('copy');
			}
			catch (error) {
				copiado = false;
			}
			document.body.removeChild(area);
			return copiado;
		};

		const copiarEnlace = async (enlace) => {
			if (navigator.clipboard && window.isSecureContext) {
				try {
					await navigator.clipboard.writeText(enlace);
					return true;
				}
				catch (error) {
					// Se intenta el método clásico cuando el permiso del portapapeles no está disponible.
				}
			}
			return copiarConSeleccion(enlace);
		};

		compartir.addEventListener('click', async () => {
			const enlace = window.location.href;
			if (navigator.share) {
				try {
					await navigator.share({ title: document.title, url: enlace });
					anunciar('Enlace compartido.', 'Compartido');
					return;
				}
				catch (error) {
					if (error && error.name === 'AbortError') {
						return;
					}
				}
			}
			if (await copiarEnlace(enlace)) {
				anunciar('Enlace copiado al portapapeles.', '¡Enlace copiado!');
				return;
			}
			anunciar('No se pudo copiar el enlace. Copia la dirección desde la barra del navegador.',
				'No se pudo compartir');
		});
	}

	const mensaje = document.getElementById('mensaje');
	const contadorMensaje = document.getElementById('contador-mensaje');
	if (mensaje && contadorMensaje) {
		const maximo = Number(mensaje.getAttribute('maxlength')) || 1000;
		const actualizarContador = () => {
			const longitud = mensaje.value.length;
			contadorMensaje.textContent = `${longitud}/${maximo}`;
			contadorMensaje.classList.toggle('cerca', longitud > 0 && longitud < 10);
			contadorMensaje.classList.toggle('completo', longitud >= 10);
		};
		mensaje.addEventListener('input', actualizarContador);
		actualizarContador();
	}

	// Ordenamiento ligero en cliente sobre las tarjetas ya renderizadas (sin tocar la API).
	const grillaCatalogo = document.getElementById('grid-catalogo');
	const ordenarCatalogo = document.getElementById('ordenar-catalogo');
	const conteoResultados = document.getElementById('conteo-resultados');

	const sincronizarConteo = () => {
		if (!conteoResultados) {
			return;
		}
		const total = grillaCatalogo ? grillaCatalogo.querySelectorAll('.curso-card').length : 0;
		const cifra = conteoResultados.querySelector('strong');
		const etiqueta = conteoResultados.querySelector('span');
		if (cifra) {
			cifra.textContent = String(total);
		}
		if (etiqueta) {
			etiqueta.textContent = total === 1 ? 'moto encontrada' : 'motos encontradas';
		}
	};

	if (grillaCatalogo && ordenarCatalogo) {
		const tarjetas = Array.from(grillaCatalogo.querySelectorAll('.curso-card'));
		tarjetas.forEach((tarjeta, indice) => {
			tarjeta.dataset.ordenOriginal = String(indice);
		});

		const numero = (tarjeta, clave) => Number(tarjeta.dataset[clave] || 0);
		const porOrdenOriginal = (a, b) => numero(a, 'ordenOriginal') - numero(b, 'ordenOriginal');

		const aplicarOrden = () => {
			const opcion = ordenarCatalogo.value;
			const ordenadas = [...tarjetas];
			if (opcion === 'menor-precio') {
				ordenadas.sort((a, b) => numero(a, 'precio') - numero(b, 'precio') || porOrdenOriginal(a, b));
			}
			else if (opcion === 'mayor-precio') {
				ordenadas.sort((a, b) => numero(b, 'precio') - numero(a, 'precio') || porOrdenOriginal(a, b));
			}
			else if (opcion === 'mayor-cilindrada') {
				ordenadas.sort((a, b) => numero(b, 'cilindrada') - numero(a, 'cilindrada') || porOrdenOriginal(a, b));
			}
			else {
				ordenadas.sort(porOrdenOriginal);
			}
			ordenadas.forEach((tarjeta) => grillaCatalogo.appendChild(tarjeta));
			sincronizarConteo();
		};

		ordenarCatalogo.addEventListener('change', aplicarOrden);
	}
	sincronizarConteo();

	window.requestAnimationFrame(() => {
		const error = document.getElementById('mensaje-error');
		if (error && error.offsetParent !== null) {
			error.focus({ preventScroll: false });
		}
	});
})();
