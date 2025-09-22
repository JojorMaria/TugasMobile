package example.myapp

class Aquarium(length: Int = 100, width: Int = 20, height: Int = 40) {
    var width: Int = width
    var length: Int = length
    var height: Int = height

    //var volume: Int
    var volume: Int = 1000
    var fishTankRatio: Int = 80

    constructor(numberOfFish: Int) : this() {
        // 2,000 cm^3 per fish + extra room so water doesn't spill
        val tank = numberOfFish * 2000 * 1.1
    }

    init {
        println("aquarium initializing")
    }

    init {
        // 1 liter = 1000 cm^3
        println("Volume: ${width * length * height / 1000} liters")
    }
    fun volume_Aquarium(): Int{
        var volume_Aq = width * height * length
        return volume_Aq;
    }

    fun getNumberofFish(): Int {
        var fishTank = fishTankRatio * width * height * length;
        var numberOfFish = (fishTank / volume) / 100;
        return numberOfFish;
    }

    fun getFishTank(): Int {
        var fishTank = (volume_Aquarium() * 8) / 10
        return fishTank;
    }

    fun printSize() {
        println(
            "Width: $width cm " +
                    "Length: $length cm " +
                    "Height: $height cm"
        )
    }
}
