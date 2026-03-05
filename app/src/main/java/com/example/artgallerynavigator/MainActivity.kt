data class Artwork(
    val title: String,
    val artist: String,
    val year: Int
)

fun main() {

    val gallery = listOf(
        Artwork("Starry Night", "Vincent van Gogh", 1889),
        Artwork("Mona Lisa", "Leonardo da Vinci", 1503),
        Artwork("The Persistence of Memory", "Salvador Dali", 1931)
    )

    var currentIndex = 0

    while (true) {
        val artwork = gallery[currentIndex]

        println("\nCurrent Artwork:")
        println("Title: ${artwork.title}")
        println("Artist: ${artwork.artist}")
        println("Year: ${artwork.year}")

        println("\nEnter command: next / previous / exit")
        val input = readLine()

        when (input) {
            "next" -> {
                currentIndex = (currentIndex + 1) % gallery.size
            }

            "previous" -> {
                currentIndex = if (currentIndex - 1 < 0)
                    gallery.size - 1
                else
                    currentIndex - 1
            }

            "exit" -> {
                println("Exiting gallery...")
                break
            }

            else -> println("Invalid command")
        }
    }
}