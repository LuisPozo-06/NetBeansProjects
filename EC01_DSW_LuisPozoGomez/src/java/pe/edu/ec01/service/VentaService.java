package pe.edu.ec01.service;

import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebService;
import pe.edu.ec01.dao.VentaDao;
import pe.edu.ec01.model.Venta;

@WebService(serviceName = "VentaService")
public class VentaService {

    @WebMethod(operationName = "listarVentas")
    public List<Venta> listarVentas() {
        VentaDao dao = new VentaDao();
        return dao.listarVentas();
    }
}
