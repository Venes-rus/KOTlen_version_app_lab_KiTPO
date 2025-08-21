package realization.types.userTypes

import realization.types.StringType
import realization.types.comparators.Comporator
import realization.types.comparators.StringComporator
import java.io.IOException
import java.io.InputStreamReader

class StringUserType : UserType {
    override fun typeName(): String {
        return "String"
    }

    override fun create(): Any {
        val rand = (Math.random() * 1000).toInt()
        return StringType("String_$rand")
    }

    override fun clone(`object`: Any): Any {
        return StringType((`object` as StringType).getStringValue())
    }

    @Throws(IOException::class)
    override fun readValue(`in`: InputStreamReader): Any {
        return `in`.read()
    }

    override fun parseValue(ss: String): Any {
        return StringType(ss)
    }

    override fun getTypeComparator(): Comporator {
        return StringComporator()
    }

    override fun toString(`object`: Any): String {
        return `object`.toString()
    }
}
