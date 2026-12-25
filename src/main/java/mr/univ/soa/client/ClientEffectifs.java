package mr.univ.soa.client;

import jakarta.xml.ws.Dispatch;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.soap.SOAPBinding;

import javax.xml.namespace.QName;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.TransformerFactory;
import java.io.StringReader;
import java.io.StringWriter;

public class ClientEffectifs {

    public static void main(String[] args) {
        try {
            String adresse = "http://127.0.0.1:8081/ws/effectifs";

            QName serviceName = new QName(
                "urn:universite:effectifs", "EffectifsService"
            );

            QName portName = new QName(
                "urn:universite:effectifs", "EffectifsPort"
            );

            Service service = Service.create(serviceName);

            service.addPort(
                portName,
                SOAPBinding.SOAP12HTTP_BINDING,
                adresse
            );

            Dispatch<Source> dispatch = service.createDispatch(
                portName, Source.class, Service.Mode.PAYLOAD
            );

            String requete =
                "<tns:effectif xmlns:tns='urn:universite:effectifs'>" +
               "<filiere>M1-IA</filiere>" +
                "<annee>2026-2027</annee>" +
                "</tns:effectif>";

            Source reponse = dispatch.invoke(
                new StreamSource(new StringReader(requete))
            );

            StringWriter resultat = new StringWriter();

            TransformerFactory.newInstance()
                .newTransformer()
                .transform(reponse, new StreamResult(resultat));

            System.out.println("Réponse du serveur :");
            System.out.println(resultat);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
