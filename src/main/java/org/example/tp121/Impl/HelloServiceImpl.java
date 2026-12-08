package org.example.tp121.Impl;


import org.example.tp121.api.HelloService;
import org.example.tp121.models.Person;
import jakarta.jws.WebService;

@WebService(
        serviceName = "HelloService",
        portName = "HelloServicePort",
        endpointInterface = "org.example.tp121.api.HelloService",
        targetNamespace = "http://api.cxf.acme.com/"
)
// AVANT (L'erreur est ici)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Bonjour, " + (name == null ? "inconnu" : name);
    }

    @Override
    public Person findPersonById(String id) {
        return new Person(id, "Ada Lovelace", 36); // maquette
    }
}