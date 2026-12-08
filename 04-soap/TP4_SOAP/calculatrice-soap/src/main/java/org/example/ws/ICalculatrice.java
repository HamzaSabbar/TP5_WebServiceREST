package org.example.ws;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

// @WebService : dit a JAX-WS que c'est un service web SOAP
@WebService
public interface ICalculatrice {

    // @WebMethod : expose cette methode via SOAP
    // @WebParam : donne un nom aux parametres dans le WSDL
    @WebMethod
    double add(@WebParam(name = "nbr1") double x,
               @WebParam(name = "nbr2") double y);

    @WebMethod
    double multiply(@WebParam(name = "nbr1") double x,
                    @WebParam(name = "nbr2") double y);

    @WebMethod
    double subtract(@WebParam(name = "nbr1") double x,
                    @WebParam(name = "nbr2") double y);

    // Q5 : gestion d'exception pour la division par zero
    @WebMethod
    double divide(@WebParam(name = "nbr1") double x,
                  @WebParam(name = "nbr2") double y) throws ArithmeticException;
}
