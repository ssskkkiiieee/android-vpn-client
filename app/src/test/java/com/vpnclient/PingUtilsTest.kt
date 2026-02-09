import org.junit.Assert.assertEquals
import org.junit.Test

class PingUtilsTest {

    @Test
    fun testPingSuccess() {
        val serverAddress = "8.8.8.8" // Example server address
        val pingResult = PingUtils.ping(serverAddress)
        assertEquals(true, pingResult.isSuccessful)
    }

    @Test
    fun testPingFailure() {
        val serverAddress = "invalid.address" // Invalid server address
        val pingResult = PingUtils.ping(serverAddress)
        assertEquals(false, pingResult.isSuccessful)
    }

    @Test
    fun testPingResponseTime() {
        val serverAddress = "8.8.8.8" // Example server address
        val pingResult = PingUtils.ping(serverAddress)
        assert(pingResult.responseTime >= 0) // Response time should be non-negative
    }
}