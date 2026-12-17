package org.mathieu.cleanrmapi.data.extensions

/**
 * Extract id at the last of URL, ex : location/3 -> 3
 * @receiver An URL
 * @return An id, such as the last segment of th URL (id) or if -1 is null.
 */

fun String.extractIdOrNull(): Int? = split("/").last().toIntOrNull()