package org.example.fileManagment

import java.io.File

/*
 @JotsaMikael
 This class provides file managing functions
 */
class FileManager {

    //create an empty file
    fun createFile(filePath: String, fileName: String, fileExtension: String) {
        if (filePath.isEmpty()) {
            val file = File("$fileName.$fileExtension")
            file.writeText("")
        } else {
            val file = File("$filePath/$fileName.$fileExtension")
            file.writeText("")
        }
        println("Created file: $filePath$fileName.$fileExtension")
    }

    //Add text to file on a new line
    fun appendTextToFile(fullFilePath: String, text: String) {
        val file = File(fullFilePath)
        var newtext = "$text\n"
        file.appendText(newtext)

    }

    //read a file
    fun readFile(fullFilePath: String): String {
        try {
            val textContent = File(fullFilePath).readText().trim()
            return textContent
        } catch (ex: Exception) {
            println("Error when trying to read file: " + ex.message)
            println(ex)
        }
        return ""
    }

    //rename a file
    fun renameFile(fullFilePath: String, newFilePath: String){
        try {
            val OgFile =  File(fullFilePath)
            val newFile =  File(newFilePath)

            OgFile.renameTo(newFile)
        }catch (ex: Exception){
            println("Error when trying to rename file: " + ex.message)
            println(ex)
        }

    }

    //delete a file
    fun deleteFile(fullFilePath: String){
        try {
            val file = File(fullFilePath)
            file.delete()

        } catch (ex: Exception) {
            println("Error when trying to delete file: " + ex.message)
            println(ex)
        }
    }
}