package cn.jingzhuan.adapt.autosize

import org.junit.Assert.assertThrows
import org.junit.Test

class AdaptConfigTest {

    @Test
    fun `designSize rejects non-finite values`() {
        assertThrows(IllegalArgumentException::class.java) {
            AdaptConfig.Builder().designSize(Float.POSITIVE_INFINITY, 640f)
        }
        assertThrows(IllegalArgumentException::class.java) {
            AdaptConfig.Builder().designSize(360f, Float.NaN)
        }
    }
}
