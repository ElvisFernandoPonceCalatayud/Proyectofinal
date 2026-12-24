package com.example.javatesting.e2e;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Crea los navegadores de las pruebas E2E usando los drivers de la carpeta
 * {@code driver/}. Si un driver no está disponible, Selenium Manager lo
 * resuelve automáticamente.
 */
public final class DriverFactory {

	public static final List<String> NAVEGADORES = List.of("chrome", "edge", "firefox");

	private static final Path CARPETA_DRIVERS = Path.of("driver");

	private DriverFactory() {
	}

	public static WebDriver crear(String navegador) {
		String nombre = navegador.toLowerCase(Locale.ROOT).trim();
		return switch (nombre) {
			case "chrome" -> {
				usarDriver("webdriver.chrome.driver", "chromedriver.exe");
				yield new ChromeDriver(opcionesChrome());
			}
			case "edge" -> {
				usarDriver("webdriver.edge.driver", "msedgedriver.exe");
				yield new EdgeDriver(opcionesEdge());
			}
			case "firefox" -> {
				usarDriver("webdriver.gecko.driver", "geckodriver.exe");
				yield new FirefoxDriver(opcionesFirefox());
			}
			default -> throw new IllegalArgumentException("Navegador no soportado: " + navegador);
		};
	}

	/**
	 * Indica si el navegador está instalado (o disponible en la caché de
	 * Selenium). Las pruebas usan esta comprobación para omitirse en equipos
	 * donde falte un navegador.
	 */
	public static boolean disponible(String navegador) {
		return switch (navegador.toLowerCase(Locale.ROOT).trim()) {
			case "chrome" -> existeNavegador("Google/Chrome/Application/chrome.exe", "Google/Chrome/Application/chrome.exe");
			case "edge" -> existeNavegador("Microsoft/Edge/Application/msedge.exe", "Microsoft/Edge/Application/msedge.exe");
			case "firefox" -> buscarFirefox().isPresent();
			default -> false;
		};
	}

	private static void usarDriver(String propiedad, String archivo) {
		Path ruta = CARPETA_DRIVERS.resolve(archivo).toAbsolutePath();
		if (Files.isRegularFile(ruta)) {
			System.setProperty(propiedad, ruta.toString());
		}
	}

	private static ChromeOptions opcionesChrome() {
		ChromeOptions opciones = new ChromeOptions();
		opciones.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1280,900",
				"--no-first-run", "--disable-search-engine-choice-screen");
		if (esHeadless()) {
			opciones.addArguments("--headless=new");
		}
		return opciones;
	}

	private static EdgeOptions opcionesEdge() {
		EdgeOptions opciones = new EdgeOptions();
		opciones.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1280,900",
				"--no-first-run", "--disable-search-engine-choice-screen");
		if (esHeadless()) {
			opciones.addArguments("--headless=new");
		}
		return opciones;
	}

	private static FirefoxOptions opcionesFirefox() {
		FirefoxOptions opciones = new FirefoxOptions();
		opciones.addArguments("--width=1280", "--height=900");
		if (esHeadless()) {
			opciones.addArguments("-headless");
		}
		buscarFirefox().ifPresent(opciones::setBinary);
		return opciones;
	}

	private static boolean esHeadless() {
		return Boolean.parseBoolean(System.getProperty("headless.e2e", "false"));
	}

	private static Optional<Path> buscarFirefox() {
		Optional<Path> instalado = Stream.of(
				enProgramFiles("Mozilla Firefox/firefox.exe"),
				enProgramFilesX86("Mozilla Firefox/firefox.exe"))
			.filter(Files::isRegularFile)
			.findFirst();
		if (instalado.isPresent()) {
			return instalado;
		}
		return buscarFirefoxEnCache();
	}

	private static Optional<Path> buscarFirefoxEnCache() {
		Path cache = Path.of(System.getProperty("user.home"), ".cache", "selenium", "firefox", "win64");
		if (!Files.isDirectory(cache)) {
			return Optional.empty();
		}
		try (Stream<Path> versiones = Files.list(cache)) {
			return versiones
				.map(version -> version.resolve("firefox.exe"))
				.filter(Files::isRegularFile)
				.max(Comparator.comparingLong(ruta -> ruta.toFile().lastModified()));
		}
		catch (IOException ex) {
			return Optional.empty();
		}
	}

	private static boolean existeNavegador(String ruta64, String ruta32) {
		return Files.isRegularFile(enProgramFiles(ruta64)) || Files.isRegularFile(enProgramFilesX86(ruta32));
	}

	private static Path enProgramFiles(String ruta) {
		String base = System.getenv().getOrDefault("ProgramFiles", "C:\\Program Files");
		return Path.of(base).resolve(ruta);
	}

	private static Path enProgramFilesX86(String ruta) {
		String base = System.getenv().getOrDefault("ProgramFiles(x86)", "C:\\Program Files (x86)");
		return Path.of(base).resolve(ruta);
	}

}
