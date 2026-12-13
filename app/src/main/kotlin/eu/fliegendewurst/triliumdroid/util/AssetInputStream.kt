package eu.fliegendewurst.triliumdroid.util

import android.annotation.SuppressLint
import java.io.Closeable
import java.io.InputStream
import java.io.OutputStream

@SuppressLint("NewApi")
class AssetInputStream(val i: InputStream, val innerContainer: Closeable) : InputStream() {
	override fun read(): Int {
		return i.read()
	}

	override fun available(): Int {
		return i.available()
	}

	override fun close() {
		i.close()
		innerContainer.close()
	}

	override fun mark(readlimit: Int) {
		i.mark(readlimit)
	}

	override fun markSupported(): Boolean {
		return i.markSupported()
	}

	override fun read(b: ByteArray?): Int {
		return i.read(b)
	}

	override fun read(b: ByteArray?, off: Int, len: Int): Int {
		return i.read(b, off, len)
	}

	override fun readAllBytes(): ByteArray? {
		return i.readAllBytes()
	}

	override fun readNBytes(b: ByteArray?, off: Int, len: Int): Int {
		return i.readNBytes(b, off, len)
	}

	override fun readNBytes(len: Int): ByteArray? {
		return i.readNBytes(len)
	}

	override fun reset() {
		i.reset()
	}

	override fun skip(n: Long): Long {
		return i.skip(n)
	}

	override fun skipNBytes(n: Long) {
		i.skipNBytes(n)
	}

	override fun transferTo(out: OutputStream?): Long {
		return i.transferTo(out)
	}

	override fun equals(other: Any?): Boolean {
		return i.equals(other)
	}

	override fun hashCode(): Int {
		return i.hashCode()
	}

	override fun toString(): String {
		return i.toString()
	}
}
