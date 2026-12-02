package two

val distances = listOf(
    "r",
    "o",
    "y",
    "g",
    "b",
    "v",
)

fun main() {
    val path =
        "ovrvgogrovygooyoggoyyygvyvgogorygrggooyogyrrvggggroogggogrvvgggyvygvogrvvooovggryoooggorgogoygrrrrogvoooyovvvoorvyggyygrooogoooyygyygyvrrvyovgryvggvoryyogvvovyvgryorrrggovygvyvyorrogoroovvyoggyoyyoyovvgovoorgvrrrgooogvgvyrvvvoyyggyvgrvgvryyoyyryvggvrvoryogggogroogvygyorgyyyogrygogyyvoogrgvggoovvgoovygrggyoyrrvogooyrgygogygggogoyvyovoggryvogyovyorggggoggrygooyyooyyygryrvgogggovoororggyogorygggvyryrogoyovgyrvoygogoyvrvvyooyooogvoovvvyoogrroovorrgooggggggovrgoovooryvyyryrorvgvyrgrgrgooygygorogygggovyrvygogyygrrrgggygrooorgovygoryyoyoooyvgygvrvrvgoyoyogygrogyogrogoyvgoroggygvgvoroyvroyrgvoyorrorroygrgovgvooyrrvyrrvgvyovyyoryogrygrrgvygogvyrogvvogyovoygrgvoyggoogovyyygyvyroryrvvvyyyorvygooggrvggrryoyvrrrrgygyoroorgrygyrrgrvgovyoooygrroovyvogyvvvrgvryggyyggryoovyvygrryoroggvrygggoogogyvyrgoggrgoyorrggvgorgvorrorogrovvvoyyygogvggrovvyyvrooyygoygryrgrgrgyogvogoggyovovovrrygrvoogyvrgyvrryvyoyygvvyogyryroyrryvogvogvygyyrvgoovrgoogygyyvogoovorrgyyyyvgggvrovgooovvrororvvoyrvogvgovovryvgygoygogggggvgvygooyovyr"


    val initialPosition = "r"

    val travelled = travel(path, initialPosition)
    println("total - pt 1: $travelled")

    val travelled2 = travel("rvvvbg", initialPosition)
    println("total: $travelled2")

    val reordered = reorder(path, "r")
    val travelled3 = travel(reordered, "r")
    println("reorder: $reordered")
    println("total: $travelled3")

//  rybryb
//  rrybyb
//  rrbbyy

//  vrvbvg
//  rvvbvg
//  rvvvbg

// groovyyoyo
// rgoovyyoyo
// rvgooyyoyo
// rvgooyyoyo
// rvgyooyoyo
// rvgyyoooyo
// rvgyyyoooo

}

private fun reorder(initialPath: String, initialPosition: String): String {
    var rearranged = ""
    var currentPosition = ""

    val splits = initialPath
        .split("")
        .filter { it.isNotEmpty() }

    var done = mutableSetOf<String>()

    splits
        .forEach {
            if (currentPosition === "") {
                currentPosition = initialPosition
            }

            if (!done.contains(it)) {
                val distance = calculateDistance(currentPosition, it)
                if (distance == 6 && !done.contains(it)) {
                    val c = splits.filter { f -> f == it }
                    done.add(it)
                    rearranged += c.joinToString("")
                    currentPosition = it
                } else {
                    val max = splits
                        .filter { f -> !done.contains(f) }
                        .map { m -> Pair(m, calculateDistance(currentPosition, m)) }
                        .sortedBy { s -> s.second }
                        .reversed()
                        .first()

                    val c = splits.filter { f -> f == max.first }
                    done.add(max.first)
                    rearranged += c.joinToString("")
                    currentPosition = max.first
                }
            }
        }

    return rearranged
}

private fun travel(
    path: String,
    initialPosition: String,
    d: Boolean = false
): Int {
    var currentPosition = ""
    var travelled = 0

    path
        .split("")
        .filter { it.isNotEmpty() }
        .forEach {
            if (currentPosition === "") {
                currentPosition = initialPosition
            }

            val distance = calculateDistance(currentPosition, it)

            if (d) println("t: $distance")

            travelled += distance

            currentPosition = it

            if (d) {
                println(currentPosition)
                println(travelled)
            }
        }

    return travelled
}

private fun calculateDistance(currentPosition: String, it: String): Int {
    val current = distances.indexOf(currentPosition)
    val next = distances.indexOf(it)

    var distance = next - current

    if (distance == 0) {
        distance = 6
    }

    if (distance < 0) {
        distance += 6
    }
    return distance
}