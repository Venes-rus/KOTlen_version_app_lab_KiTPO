package realization.types

class StringType {
    private var value = ""

    constructor(value: String) {
        this.value = value
    }

    fun getStringValue(): String {
        return value
    }

    fun setStringValue(value: String) {
        this.value = value
    }

    override fun toString(): String {
        return value
    }
}
