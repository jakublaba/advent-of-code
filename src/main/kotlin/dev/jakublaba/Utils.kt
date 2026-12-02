package dev.jakublaba

import io.github.cdimascio.dotenv.dotenv
import java.io.InputStream
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.Files
import java.nio.file.Path
import java.time.Year

const val BASE_URL: String = "https://adventofcode.com"

private val httpClient: HttpClient = HttpClient.newHttpClient()

private val sessionToken: String by lazy {
    dotenv()["AOC_SESSION"] ?: error("Missing AOC_SESSION in .env")
}

private val inputDir = Path.of("src/main/resources/aoc_input")

/**
 * Probably overengineered but fuck it.
 *
 * Helper utility to obtain Advent of Code input programmatically rather than via manual download.
 * Requires `.env` with your session cookie to authenticate.
 *
 * The results are cached to project's resources, so subsequent calls don't make extra HTTP calls.
 *
 * @param day Day for which you want to obtain the input, required.
 * @param year Year for which you want to obtain the input, optional (defaults to current year).
 * @return Puzzle input for chosen date as [InputStream]
 */
fun getInput(
    day: Int,
    year: Int = Year.now().value,
): InputStream {
    val inputFile = inputDir
        .resolve(year.toString())
        .resolve("day$day.txt")

    if (Files.exists(inputFile)) {
        return Files.newInputStream(inputFile)
    }

    val url = "$BASE_URL/$year/day/$day/input"

    val req = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .header("Cookie", "session=$sessionToken")
        .header("User-Agent", "dev.jakublaba personal aoc input download utility")
        .GET()
        .build()

    val res = httpClient.send(req, HttpResponse.BodyHandlers.ofInputStream())

    if (res.statusCode() != 200) {
        res.body().close()
        error("Failed to fetch AoC input: HTTP ${res.statusCode()}")
    }

    Files.createDirectories(inputFile.parent)

    res.body().use { Files.copy(it, inputFile) }

    return Files.newInputStream(inputFile)
}
