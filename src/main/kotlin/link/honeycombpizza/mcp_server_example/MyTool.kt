package link.honeycombpizza.mcp_server_example

import org.springframework.ai.tool.annotation.Tool

class MyTool {
	private val weathers = arrayOf("Sunny","Rainy","Cloudy")
	@Tool
	fun getWeather(location:String) = weathers.random()
}