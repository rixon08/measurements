package com.arconsis.documentmeasure

import android.content.res.Resources
import androidx.annotation.NonNull
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler

/** MeasurePlugin */
class DocumentMeasurePlugin : FlutterPlugin, MethodCallHandler {
	private lateinit var channel: MethodChannel

	override fun onAttachedToEngine(@NonNull flutterPluginBinding: FlutterPlugin.FlutterPluginBinding) {
		channel = MethodChannel(flutterPluginBinding.binaryMessenger, "documentmeasure")
		channel.setMethodCallHandler(this)
	}


	override fun onDetachedFromEngine(@NonNull binding: FlutterPlugin.FlutterPluginBinding) {
		channel.setMethodCallHandler(null)
	}

	override fun onMethodCall(call: MethodCall, result: MethodChannel.Result) {
		if (call.method == "getPhysicalPixelsPerInch") {
			result.success(Resources.getSystem().displayMetrics.xdpi)
		} else {
			result.notImplemented()
		}
	}
}
