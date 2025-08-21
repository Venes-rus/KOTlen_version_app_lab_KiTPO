package realization.types

class DoubleType {
    private var value = 0.0

    constructor(value: Double) {
        this.value = value
    }

    fun getDoubleValue(): Double {
        return value
    }

    fun setDoubleValue(value: Double) {
        this.value = value
    }

    override fun toString(): String {
        return value.toString()
    }
}
