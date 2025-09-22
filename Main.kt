package example.myapp

fun buildAquarium() {
    val aquarium1 = Aquarium()
    aquarium1.printSize()
    // default height and length
    val aquarium2 = Aquarium(width = 25)
    aquarium2.printSize()
    // default width
    val aquarium3 = Aquarium(height = 35, length = 110)
    aquarium3.printSize()
    // everything custom
    val aquarium4 = Aquarium(width = 25, height = 35, length = 110)
    aquarium4.printSize()

    println("\n=== AQUARIUM 5 ===")
    val aquarium5 = Aquarium()
    print("Volume Aquarium : ")
    println(aquarium5.volume_Aquarium())
    print ("Hasil dari GetNumberOfFish : ")
    println(aquarium5.getNumberofFish())
    print ("Hasil dari GetFishTank :  ")
    println(aquarium5.getFishTank())
    }

fun buildAquarium2() {
    val aquarium6 = Aquarium(numberOfFish = 29)
    aquarium6.printSize()
    println("Volume: ${aquarium6.width * aquarium6.length * aquarium6.height / 1000} liters")
    aquarium6.volume = 70
    aquarium6.printSize()
}

fun main(arg:Array<String>) {
    buildAquarium()
}
