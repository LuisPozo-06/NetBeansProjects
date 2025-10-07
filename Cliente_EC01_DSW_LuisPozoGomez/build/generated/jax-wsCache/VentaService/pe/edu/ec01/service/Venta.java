
package pe.edu.ec01.service;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para venta complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="venta"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="codigoBici" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dniAsesor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="idVenta" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="nombreAsesor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="nombreBici" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="stock" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "venta", propOrder = {
    "codigoBici",
    "dniAsesor",
    "idVenta",
    "nombreAsesor",
    "nombreBici",
    "stock"
})
public class Venta {

    protected String codigoBici;
    protected String dniAsesor;
    protected int idVenta;
    protected String nombreAsesor;
    protected String nombreBici;
    protected int stock;

    /**
     * Obtiene el valor de la propiedad codigoBici.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoBici() {
        return codigoBici;
    }

    /**
     * Define el valor de la propiedad codigoBici.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoBici(String value) {
        this.codigoBici = value;
    }

    /**
     * Obtiene el valor de la propiedad dniAsesor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDniAsesor() {
        return dniAsesor;
    }

    /**
     * Define el valor de la propiedad dniAsesor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDniAsesor(String value) {
        this.dniAsesor = value;
    }

    /**
     * Obtiene el valor de la propiedad idVenta.
     * 
     */
    public int getIdVenta() {
        return idVenta;
    }

    /**
     * Define el valor de la propiedad idVenta.
     * 
     */
    public void setIdVenta(int value) {
        this.idVenta = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreAsesor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreAsesor() {
        return nombreAsesor;
    }

    /**
     * Define el valor de la propiedad nombreAsesor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreAsesor(String value) {
        this.nombreAsesor = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreBici.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreBici() {
        return nombreBici;
    }

    /**
     * Define el valor de la propiedad nombreBici.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreBici(String value) {
        this.nombreBici = value;
    }

    /**
     * Obtiene el valor de la propiedad stock.
     * 
     */
    public int getStock() {
        return stock;
    }

    /**
     * Define el valor de la propiedad stock.
     * 
     */
    public void setStock(int value) {
        this.stock = value;
    }

}
