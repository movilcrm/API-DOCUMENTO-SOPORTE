package com.ApiDctoSoporte.Service.wp_ami;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiDctoSoporte.Projection.TblDctosDTO;
import com.ApiDctoSoporte.Projection.TblDctosDTO1;
import com.ApiDctoSoporte.Repository.wp_ami.TblDctosRepoWp_ami;

@Service
public class TblDctosServiceWp_ami {
	
	@Autowired
	TblDctosRepoWp_ami tblDctosRepoWp_ami;
	
	public  List<TblDctosDTO> listaDcto(int idLocal, int indicador, int idTipoOrden, int idDcto, Double xPorcentajeRteIva, Double xPorcentajeRteFuente ){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.listaDcto(idLocal, indicador, idTipoOrden, idDcto, xPorcentajeRteIva, xPorcentajeRteFuente);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaUnDcto(int idLocal, int IdTipoOrden, int Indicador, int idDcto ){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.listaUnDcto(idLocal, IdTipoOrden, Indicador, idDcto);
		
		return lista;
		
	}
	
	public List<TblDctosDTO> listaUnDctoFCH(int idLocal, int IdTipoOrden, int idDcto, int Indicador){
		
		List<TblDctosDTO>  lista = tblDctosRepoWp_ami.listaUnDctoFCH(idLocal, IdTipoOrden, idDcto, Indicador);
		
		return lista;
	}
	
	public Integer listaUnDctoIdOrden(int idLocal, int IdTipoOrden, int idDcto, int Indicador) {
		
		Integer idOrden = tblDctosRepoWp_ami.listaUnDctoIdOrden(idLocal, IdTipoOrden, idDcto, Indicador);
		
		return idOrden;
	}
	
	
	public List<TblDctosDTO1> listaUnDctoFCH1(int idLocal, int IdTipoOrden, int idorden){
		
		List<TblDctosDTO1> lista = tblDctosRepoWp_ami.listaUnDctoFCH1(idLocal, IdTipoOrden, idorden);
		
		return lista;
		
	}
	
	public List<TblDctosDTO> detallaUnPedidoCopia(int IdTipoOrden, int idorden, int idLocal){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.detallaUnPedidoCopia(IdTipoOrden, idorden, idLocal);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDctoNE(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.listaDctoNE(idLocal, IdTipoOrden, idDcto);
		
		return lista;
		
	}
	
	public List<TblDctosDTO> listaDctoNomina(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.listaDctoNomina(idLocal, IdTipoOrden, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDocumentoSoporteFCH(int idLocal, int IdTipoOrden, int idDicador, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.listaDocumentoSoporteFCH(idLocal, IdTipoOrden, idDicador, idDcto);
		
		return lista;
	}
	
	public Integer obtenerIdOrden(int idLocal, int IdTipoOrden, int idDcto) {
		
		Integer idOrden = tblDctosRepoWp_ami.obtenerIdOrden(idLocal, IdTipoOrden, idDcto);
		
		return idOrden;
	}
	
	public List<TblDctosDTO> obtenerDctoOriginal(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoWp_ami.obtenerDctoOriginal(idLocal, IdTipoOrden, idDcto);
		
		return lista;
		
	}
	
	
	public Integer obtenerIdDctoNew(int idLocalCruce, int IdTipoOrdenCruce, int idOrdenCruce, int idDctoCruce) {
		
		Integer iddcto = tblDctosRepoWp_ami.obtenerIdDctoNew(idLocalCruce, IdTipoOrdenCruce, idOrdenCruce, idDctoCruce);
		
		return iddcto;
	}
	
	public Integer obtenerIdTipoOrdenNew(int idLocalCruce, int IdTipoOrdenCruce, int idOrdenCruce, int idDctoCruce) {
		
		Integer idTipoOrden = tblDctosRepoWp_ami.obtenerIdTipoOrdenNew(idLocalCruce, IdTipoOrdenCruce, idOrdenCruce, idDctoCruce);
		
		return idTipoOrden;
	}

}
