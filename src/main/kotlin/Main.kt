package org.example

import org.example.PCInfo.PcInfoRetrieval
import org.example.fileManagment.FileManager
import java.io.File

fun main() {
    val fileManager = FileManager()

    //create file
    //fileManager.createFile("","test","txt")
    //append text
    //fileManager.appendTextToFile("test.txt","For someone who was never meant for this world...")
    //append again
    //fileManager.appendTextToFile("test.txt","I have to confess I'm having a hard time leaving it")

    //read file
    //val text = fileManager.readFile("test.txt")
    //println(text)

    //rename a file
    //fileManager.renameFile("test.txt","Gataga.txt")

    //delete a file
    //fileManager.deleteFile("Gataga.txt")

    //get system infos
    val pcInfoRetrieval = PcInfoRetrieval()
    val osInfo = pcInfoRetrieval.getOSVersionInfo()
    val hwInfo = pcInfoRetrieval.getHardwareInfo()

    println("os family: ${osInfo.osFamily}, bitness: ${osInfo.osBitness}, version: ${osInfo.osVersion} ,build number: ${osInfo.osBuildNumber}")

    //get harware infos
    println("Memory ${hwInfo.memory}, Disks ${hwInfo.diskStores}")
}