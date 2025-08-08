package com.ApiDctoSoporte.Service.ticmov_invercolok;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ApiDctoSoporte.Projection.TblAgendaLogVisitasDTO;
import com.ApiDctoSoporte.Repository.ticmov_invercolok.TblAgendaLogVisitasTicmov_invercolokRepo;

@Service
public class TblAgendaLogVisitasTicmov_invercolokService {
	
	@Autowired
	TblAgendaLogVisitasTicmov_invercolokRepo tblAgendaLogVisitasTicmov_invercolokRepo;
	
	public List<TblAgendaLogVisitasDTO>  listaOrdenFCH(int idLocal, int idTipoOrden, int idOrden){
		
		List<TblAgendaLogVisitasDTO> lista = tblAgendaLogVisitasTicmov_invercolokRepo.listaOrdenFCH(idLocal, idTipoOrden, idOrden);
		
		return lista;
		
	}

}
