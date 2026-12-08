package org.example.ws;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public interface IBanque {

    // consulter le solde d'un compte
    @WebMethod
    double consulterSolde(@WebParam(name = "id") int id);

    // retirer une somme
    @WebMethod
    boolean retirer(@WebParam(name = "id") int id,
                    @WebParam(name = "montant") double montant);

    // deposer une somme
    @WebMethod
    boolean deposer(@WebParam(name = "id") int id,
                    @WebParam(name = "montant") double montant);

    // recuperer l'objet compte complet
    @WebMethod
    Compte getCompte(@WebParam(name = "id") int id);
}
