package br.com.erudio.greeting_service.controllers

import br.com.erudio.greeting_service.GreetingConfiguration
import br.com.erudio.greeting_service.model.Greeting
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.atomic.AtomicLong

@RestController

class GreetingController {

    val counter: AtomicLong = AtomicLong()
    @Autowired
    private lateinit var configuration: GreetingConfiguration

    @RequestMapping("/greeting")
    fun greeting(@RequestParam(value = "name", defaultValue = "") name: String?): Greeting {
        var valueName = name
        if(name!!.isEmpty()) valueName = configuration.defaultValue
        return Greeting(counter.incrementAndGet(), "${configuration.greeting}, $valueName!")
    }

}