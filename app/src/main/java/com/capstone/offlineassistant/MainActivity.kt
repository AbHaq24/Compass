package com.capstone.offlineassistant

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.media.MediaRecorder
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    companion object {
        private const val REQUEST_RECORD_AUDIO = 1001
    }

    private lateinit var startRecordingButton: Button
    private lateinit var stopRecordingButton: Button
    private lateinit var recordingStatusText: TextView
    private lateinit var savedFileText: TextView

    private var mediaRecorder: MediaRecorder? = null
    private var isRecording = false
    private var currentOutputFile: File? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        startRecordingButton = findViewById(R.id.startRecordingButton)
        stopRecordingButton = findViewById(R.id.stopRecordingButton)
        recordingStatusText = findViewById(R.id.recordingStatusText)
        savedFileText = findViewById(R.id.savedFileText)

        startRecordingButton.setOnClickListener {
            onStartRecordingClicked()
        }

        stopRecordingButton.setOnClickListener {
            stopRecording()
        }

        updateUiForIdle()
    }

    private fun onStartRecordingClicked() {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            startRecording()
        } else {
            requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), REQUEST_RECORD_AUDIO)
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_RECORD_AUDIO) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startRecording()
            } else {
                recordingStatusText.text = "Recording status: Microphone permission denied"
                Toast.makeText(
                    this,
                    "Microphone permission is required to record audio",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun createMediaRecorder(): MediaRecorder {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(this)
        } else {
            @Suppress("DEPRECATION")
            MediaRecorder()
        }
    }

    private fun createOutputFile(): File {
        val outputDir = getExternalFilesDir(Environment.DIRECTORY_MUSIC) ?: filesDir
        if (!outputDir.exists()) {
            outputDir.mkdirs()
        }
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        return File(outputDir, "recording_$timestamp.m4a")
    }

    private fun startRecording() {
        if (isRecording) return

        val outputFile = createOutputFile()
        currentOutputFile = outputFile

        val recorder = createMediaRecorder()
        try {
            recorder.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioSamplingRate(16000)
                setAudioEncodingBitRate(64000)
                setOutputFile(outputFile.absolutePath)
                prepare()
                start()
            }
            mediaRecorder = recorder
            isRecording = true
            startRecordingButton.isEnabled = false
            stopRecordingButton.isEnabled = true
            recordingStatusText.text = "Recording status: Recording..."
            savedFileText.text = "Saving to: ${outputFile.name}"
        } catch (e: Exception) {
            releaseRecorderSafely(recorder)
            mediaRecorder = null
            isRecording = false
            updateUiForIdle()
            recordingStatusText.text = "Recording status: Error starting (${e.localizedMessage ?: "unknown"})"
            Toast.makeText(this, "Failed to start recording", Toast.LENGTH_SHORT).show()
        }
    }

    private fun stopRecording() {
        val recorder = mediaRecorder ?: return
        try {
            if (isRecording) {
                recorder.stop()
            }
            val savedPath = currentOutputFile?.absolutePath ?: "Unknown"
            recordingStatusText.text = "Recording status: Saved"
            savedFileText.text = "Saved file: $savedPath"
            Toast.makeText(this, "Recording saved", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            recordingStatusText.text = "Recording status: Error stopping (${e.localizedMessage ?: "unknown"})"
            Toast.makeText(this, "Failed to stop recording cleanly", Toast.LENGTH_SHORT).show()
        } finally {
            releaseRecorderSafely(recorder)
            mediaRecorder = null
            isRecording = false
            updateUiForIdle()
        }
    }

    private fun releaseRecorderSafely(recorder: MediaRecorder?) {
        if (recorder == null) return
        try {
            recorder.reset()
        } catch (_: Exception) {
        }
        try {
            recorder.release()
        } catch (_: Exception) {
        }
    }

    private fun updateUiForIdle() {
        startRecordingButton.isEnabled = true
        stopRecordingButton.isEnabled = false
    }

    override fun onDestroy() {
        if (isRecording) {
            try {
                mediaRecorder?.stop()
            } catch (_: Exception) {
            }
        }
        releaseRecorderSafely(mediaRecorder)
        mediaRecorder = null
        isRecording = false
        super.onDestroy()
    }
}
