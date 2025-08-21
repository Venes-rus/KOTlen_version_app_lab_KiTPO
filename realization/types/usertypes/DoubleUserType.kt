package realization.types.userTypes

import realization.types.DoubleType
import realization.types.comparators.Comporator
import realization.types.comparators.DoubleComporator
import java.io.IOException
import java.io.InputStreamReader

class DoubleUserType : UserType {
    override fun typeName(): String {
        return "Double"
    }

    override fun create(): Any {
        val rand = Math.random() * 1000.0
        return DoubleType(rand)
    }

    override fun clone(`object`: Any): Any {
        return DoubleType((`object` as DoubleType).getDoubleValue())
    }

    @Throws(IOException::class)
    override fun readValue(`in`: InputStreamReader): Any {
        return `in`.read()
    }

    override fun parseValue(ss: String): Any {
        return DoubleType(ss.toDouble())
    }

    override fun getTypeComparator(): Comporator {
        return DoubleComporator()
    }

    override fun toString(`object`: Any): String {
        return `object`.toString()
    }
}
