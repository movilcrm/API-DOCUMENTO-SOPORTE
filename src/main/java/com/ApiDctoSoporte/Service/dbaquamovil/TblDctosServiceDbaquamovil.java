package com.ApiDctoSoporte.Service.dbaquamovil;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiDctoSoporte.Model.dbaquamovil.TblDctosDbaquamovil;
import com.ApiDctoSoporte.Projection.TblDctosDTO;
import com.ApiDctoSoporte.Repository.dbaquamovil.TblDctosRepoDbaquamovil;

@Service
public class TblDctosServiceDbaquamovil {
	
	@Autowired
	TblDctosRepoDbaquamovil tblDctosRepoDbaquamovil;
	
	public List<Integer> listaDctos(int idLocal, int idPeriodo ){
		
		List<Integer> lista = tblDctosRepoDbaquamovil.listaDctos(idLocal, idPeriodo);
		
		return lista;
		
	}
	
	public List<Integer> listaDctosSinFinanciacion(int idLocal, int idPeriodo){
		
		List<Integer> lista = tblDctosRepoDbaquamovil.listaDctosSinFinanciacion(idLocal, idPeriodo);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDcto(int idLocal, int indicador, int idTipoOrden, int idDcto, Double xPorcentajeRteIva, Double xPorcentajeRteFuente ){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaDcto(idLocal, indicador, idTipoOrden, idDcto, xPorcentajeRteIva, xPorcentajeRteFuente);
		
		return lista;
		
	}
	
	public List<TblDctosDTO> listaUnDcto(int idLocal, int IdTipoOrden, int Indicador, int idDcto ){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaUnDcto(idLocal, IdTipoOrden, Indicador, idDcto);
		
		return lista;
		
	}
	
	public  List<TblDctosDTO> listaUnDctoFCH(int idLocal, int IdTipoOrden, int idDcto, int Indicador){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaUnDctoFCH(idLocal, IdTipoOrden, idDcto, Indicador);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaNotaFCH(int idLocal, int IdTipoOrden, int idPeriodo, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaNotaFCH(idLocal, IdTipoOrden, idPeriodo, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDctoNC(int idLocal, int idPeriodo){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaDctoNC(idLocal, idPeriodo);
		
		return lista;
		
	}
	
	public List<TblDctosDTO> listaDctoNE(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaDctoNE(idLocal, IdTipoOrden, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDctoNomina(int idLocal, int IdTipoOrden, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaDctoNomina(idLocal, IdTipoOrden, idDcto);
		
		return lista;
	}
	
	public List<TblDctosDTO> listaDocumentoSoporteFCH(int idLocal, int IdTipoOrden, int idDicador, int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.listaDocumentoSoporteFCH(idLocal, IdTipoOrden, idDicador, idDcto);
		
		return lista;
	}
	
	public Integer obtenerIdOrden(int idLocal, int IdTipoOrden, int idDcto) {
		
		Integer idOrden = tblDctosRepoDbaquamovil.obtenerIdOrden(idLocal, IdTipoOrden, idDcto);
		
		return idOrden;
	}
	
	public  Integer obtenerIdDctoNew(int idLocalCruce, int IdTipoOrdenCruce, int idOrdenCruce, int idDctoCruce) {
		
		Integer idDcto = tblDctosRepoDbaquamovil.obtenerIdDctoNew(idLocalCruce, IdTipoOrdenCruce, idOrdenCruce, idDctoCruce);
		
		return idDcto;
	}
	
	public Integer obtenerIdTipoOrdenNew(int idLocalCruce, int IdTipoOrdenCruce, int idOrdenCruce, int idDctoCruce) {
		
		Integer idOrden = tblDctosRepoDbaquamovil.obtenerIdTipoOrdenNew(idLocalCruce, IdTipoOrdenCruce, idOrdenCruce, idDctoCruce);
		
		return idOrden;
	}
	
	public List<TblDctosDTO> obtenerDctoOriginal(int idLocal, int IdTipoOrden,  int idDcto){
		
		List<TblDctosDTO> lista = tblDctosRepoDbaquamovil.obtenerDctoOriginal(idLocal, IdTipoOrden,  idDcto);
		
		return lista;
	}
	

}
