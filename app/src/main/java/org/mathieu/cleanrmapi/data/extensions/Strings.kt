package org.mathieu.cleanrmapi.data.extensions

/**
 * Extracts the ID at the end of a URL, ex: ".../location/3" -> 3.
 *
 * @receiver The URL.
 * @return The ID, or null if the end of the URL is not a number.
 */
fun String.extractIdOrNull(): Int? = split("/").last().toIntOrNull()
