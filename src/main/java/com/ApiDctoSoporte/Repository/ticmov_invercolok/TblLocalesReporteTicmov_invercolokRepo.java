package com.ApiDctoSoporte.Repository.ticmov_invercolok;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ApiDctoSoporte.Projection.TblDctosDTO;
import com.ApiDctoSoporte.Projection.TblLocalesReporteDTO;
import com.ApiDctoSoporte.Model.ticmov_invercolok.TblLocalesReporteTicmov_invercolok;

@Repository
public interface TblLocalesReporteTicmov_invercolokRepo extends JpaRepository<TblLocalesReporteTicmov_invercolok, Integer> {
	
	
	@Query(value =  "select * "
			+ " from ticmov_invercolok.dbo.tbllocalesreporte "
			+ "where idlocal= ?1 "
			+ " and idreporte= ?2 ",
            nativeQuery = true)
	  List<TblLocalesReporteDTO> findByIdLocalAndIdReporte(int idLocal,  int idReporte );

}
