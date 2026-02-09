package com.vpnclient.security

import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec
import android.util.Base64

object Encryption {
    private const val ALGORITHM = "AES"
    private const val TRANSFORMATION = "AES/ECB/PKCS5Padding"

    fun generateKey(): String {
        val keyGen: KeyGenerator = KeyGenerator.getInstance(ALGORITHM)
        keyGen.init(256) // You can use 128 or 192 bits as well
        val secretKey: SecretKey = keyGen.generateKey()
        return Base64.encodeToString(secretKey.encoded, Base64.DEFAULT)
    }

    fun encrypt(data: String, key: String): String {
        val secretKeySpec = SecretKeySpec(Base64.decode(key, Base64.DEFAULT), ALGORITHM)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec)
        val encryptedData = cipher.doFinal(data.toByteArray())
        return Base64.encodeToString(encryptedData, Base64.DEFAULT)
    }

    fun decrypt(encryptedData: String, key: String): String {
        val secretKeySpec = SecretKeySpec(Base64.decode(key, Base64.DEFAULT), ALGORITHM)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec)
        val decryptedData = cipher.doFinal(Base64.decode(encryptedData, Base64.DEFAULT))
        return String(decryptedData)
    }
}