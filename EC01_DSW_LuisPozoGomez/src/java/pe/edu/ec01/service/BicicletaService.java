package pe.edu.ec01.service;

import java.util.List;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import pe.edu.ec01.dao.BicicletaDao;
import pe.edu.ec01.model.Bicicleta;

@WebService(serviceName = "BicicletaService")
public class BicicletaService {

    @WebMethod(operationName = "buscarPorStock")
    public List<Bicicleta> buscarPorStock(@WebParam(name = "stockIngresado") int stockIngresado) {
        BicicletaDao dao = new BicicletaDao();
        return dao.buscarPorStock(stockIngresado);
    }
}
