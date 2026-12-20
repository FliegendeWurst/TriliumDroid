package eu.fliegendewurst.triliumdroid.sync

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Base64

class SyncBlobSizeTest {
	private fun encode(data: ByteArray): String =
		Base64.getEncoder().encodeToString(data)

	@Test
	fun smallContentIsDecoded() {
		val data = byteArrayOf(1, 2, 3, 4, 5)
		val result = Sync.decodeContentWithinLimit(encode(data), 100)
		assertArrayEquals(data, result)
	}

	@Test
	fun emptyContentIsDecoded() {
		val result = Sync.decodeContentWithinLimit(encode(ByteArray(0)), 100)
		assertArrayEquals(ByteArray(0), result)
	}

	@Test
	fun contentAtLimitIsDecoded() {
		val data = ByteArray(99) { it.toByte() }
		val result = Sync.decodeContentWithinLimit(encode(data), 99)
		assertEquals(99, result!!.size)
		assertArrayEquals(data, result)
	}

	@Test
	fun oversizedContentIsRejected() {
		val data = ByteArray(100) { it.toByte() }
		assertNull(Sync.decodeContentWithinLimit(encode(data), 99))
	}

	@Test
	fun contentMatchingSyncLimitIsAccepted() {
		val data = ByteArray(Sync.MAX_BLOB_CONTENT_SIZE) { (it % 256).toByte() }
		val result = Sync.decodeContentWithinLimit(encode(data), Sync.MAX_BLOB_CONTENT_SIZE)
		assertEquals(Sync.MAX_BLOB_CONTENT_SIZE, result!!.size)
		assertArrayEquals(data, result)
	}

	@Test
	fun contentExceedingSyncLimitIsRejected() {
		val data = ByteArray(Sync.MAX_BLOB_CONTENT_SIZE + 1)
		assertNull(Sync.decodeContentWithinLimit(encode(data), Sync.MAX_BLOB_CONTENT_SIZE))
	}

	@Test
	fun invalidBase64IsRejected() {
		assertNull(Sync.decodeContentWithinLimit("!!not base64!!", 100))
	}

	@Test
	fun truncatedBase64OversizedInputIsRejected() {
		// server-truncated content: exact base64 boundary cut of a >limit blob
		// must be rejected instead of storing corrupt data
		val data = ByteArray(Sync.MAX_BLOB_CONTENT_SIZE + 3000) { (it % 256).toByte() }
		val truncated = encode(data).take(encode(data).length - 8)
		assertNull(Sync.decodeContentWithinLimit(truncated, Sync.MAX_BLOB_CONTENT_SIZE))
	}
}
