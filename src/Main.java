import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class Main {
    public static void main(String[] args) {
        // 1. Příprava testovacích dat
        Autor autor1 = new Autor("Stepan", "Andrlik");
        Vydavatel vydavatel1 = new Vydavatel("Albatros", 2026);
        String[] zanry = {"Roman", "Povidka"};
        Kniha kniha1 = new Kniha(154665546, "kniha!", autor1, vydavatel1, zanry);

        try {
            // 2. Inicializace XML builderu
            var db = DocumentBuilderFactory.newInstance();
            var builder = db.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Kořenový element <katalog>
            Element katalog = doc.createElement("katalog");
            doc.appendChild(katalog);

            // Element <kniha>
            Element kniha = doc.createElement("kniha");

            // ISBN
            Element isbn = doc.createElement("isbn");
            isbn.appendChild(doc.createTextNode(String.valueOf(kniha1.getIsbn())));

            // Název
            Element nazev = doc.createElement("nazev");
            nazev.appendChild(doc.createTextNode(kniha1.getNazev()));

            // Autor
            Element autor = doc.createElement("autor");
            Element jmeno = doc.createElement("jmeno");
            Element prijmeni = doc.createElement("prijmeni");

            jmeno.appendChild(doc.createTextNode(autor1.getJmeno()));
            prijmeni.appendChild(doc.createTextNode(autor1.getPrijmeni()));

            autor.appendChild(jmeno);
            autor.appendChild(prijmeni);

            // Vydavatel
            Element vydavatel = doc.createElement("vydavatel");
            Element nazevVydavatele = doc.createElement("nazevVydavatele");
            Element rokVydani = doc.createElement("rokVydani");

            nazevVydavatele.appendChild(doc.createTextNode(vydavatel1.getNazev()));
            rokVydani.appendChild(doc.createTextNode(String.valueOf(vydavatel1.getRokVydani())));

            vydavatel.appendChild(nazevVydavatele);
            vydavatel.appendChild(rokVydani);

            // Žánry
            Element seznamZanru = doc.createElement("seznamZanru");
            for (String z : zanry) {
                Element zanr = doc.createElement("zanr");
                zanr.appendChild(doc.createTextNode(z));
                seznamZanru.appendChild(zanr);
            }

            // Skládání elementů dohromady
            kniha.appendChild(isbn);
            kniha.appendChild(nazev);
            kniha.appendChild(autor);
            kniha.appendChild(vydavatel);
            kniha.appendChild(seznamZanru);
            katalog.appendChild(kniha);

            // 3. Transformace (zápis do souboru)
            Transformer transformer = TransformerFactory.newInstance().newTransformer();

            // Nastavení pro pěkné formátování (odsazení)
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

            // Provedení transformace
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult("vystup.xml");
            transformer.transform(source, result);

            System.out.println("Soubor 'vystup.xml' byl vytvořen.");

        } catch (ParserConfigurationException | TransformerException e) {
            e.printStackTrace();
        }
    }
}