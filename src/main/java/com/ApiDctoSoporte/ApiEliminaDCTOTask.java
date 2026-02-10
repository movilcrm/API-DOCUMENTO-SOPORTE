package com.ApiDctoSoporte;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ApiDctoSoporte.Projection.TblDctosDTO;
import com.ApiDctoSoporte.Projection.TblLocalesDTO;
import com.ApiDctoSoporte.Repository.dbaquamovil.TblDctosRepoDbaquamovil;
import com.ApiDctoSoporte.Repository.ticmov_invercolok.TblDctosRepoTicmov_invercolok;
import com.ApiDctoSoporte.Repository.wp_ami.TblDctosRepoWp_ami;
import com.ApiDctoSoporte.Service.dbaquamovil.TblDctosServiceDbaquamovil;
import com.ApiDctoSoporte.Service.dbaquamovil.TblLocalesServiceDbaquamovil;
import com.ApiDctoSoporte.Service.ticmov_invercolok.TblContableRetencionService;
import com.ApiDctoSoporte.Service.ticmov_invercolok.TblDctosServiceTicmov_invercolok;
import com.ApiDctoSoporte.Service.ticmov_invercolok.TblLocalesServiceTicmov_invercolok;
import com.ApiDctoSoporte.Service.wp_ami.TblDctosServiceWp_ami;
import com.ApiDctoSoporte.Service.wp_ami.TblLocalesServiceWp_ami;

@Component
public class ApiEliminaDCTOTask  implements Runnable{
	
	Thread hilo;
    //
    private Integer idLocal;
    private Integer idTipoOrden;
    private Integer indicador;
    private Integer idDcto;
    private String json;
    private String resolucion;
    private String prefijo;
    private String sistema;
    private String nombreLocal;
    private String direccionLocal;
    private String telefonoLocal;
    private String ciudadLocal;
    private String emailLocal;
    private Integer idApiFinancia;
	
    

	

	@Autowired
    TblContableRetencionService tblContableRetencionService;
    
    @Autowired
    TblDctosServiceDbaquamovil tblDctosServiceDbaquamovil;
    
    @Autowired
    TblDctosServiceTicmov_invercolok tblDctosServiceTicmov_invercolok;
    
    @Autowired
    TblDctosServiceWp_ami tblDctosServiceWp_ami;
    
    @Autowired
    TblLocalesServiceDbaquamovil tblLocalesServiceDbaquamovil;
    
    @Autowired
    TblLocalesServiceTicmov_invercolok tblLocalesServiceTicmov_invercolok;
    
    @Autowired
    TblLocalesServiceWp_ami tblLocalesServiceWp_ami;
    
    @Autowired
    TblDctosRepoDbaquamovil tblDctosRepoDbaquamovil;
    
    @Autowired
    TblDctosRepoTicmov_invercolok tblDctosRepoTicmov_invercolok;
    
    @Autowired
    TblDctosRepoWp_ami tblDctosRepoWp_ami;
    
    
    @Override
    public void run() {

        System.out.println("ApiNETask iniciando.");

        //
        int xBandera = 0;
        int xTipoTrabajador = 1000;
        int xPeriodoNomina = 1001;
        int xTipoContrato = 1002;
        int xSubTipoTrabajador = 1003;
        Integer xCategoriaDevengado = 1400;
        int xCategoriaDeduccion = 1800;
        //
        int xIdMedioPagoEfectivo = 1;
        int xIdMedioPagoBanco = 2;
        boolean xLayoffsOk = false;
        
        Integer xIdPersona_juridica = 1;
        Integer xIdPersona_natural = 2;
        
        Integer indicador = 1;
        Integer xTax_id = 1;
        
        
        Integer type_document_id = 13;
        
        
        //-------------------------------- INSERTA EN LA BASE DE DATOS UN NUEVO DOCUMENTO CON MISMA LA INFORMACION DEL DOCUMENTO ORIGINAL----------------------------
        
        Integer idDctoNew = 0;
        Integer idTipoOrdenNew = 0;
        
      //REDIRECCION BASE DE DATOS 
		 switch (getSistema().toLowerCase()) {
        case "marketing":	  	        	 
       	 System.out.println("Ingresò a marketing");       	 
       	Integer idOrdenOriginal = tblDctosServiceDbaquamovil.obtenerIdOrden(idLocal, idTipoOrden, idDcto);
       	System.out.println("idOrdenOriginal es " + idOrdenOriginal);
       	      	
       	tblDctosRepoDbaquamovil.ingresaAjusteDctoSoporteDetalle(idLocal, idTipoOrden, idOrdenOriginal); //tblDctosOrdenesDetalle       	
       	tblDctosRepoDbaquamovil.ingresaAjusteDctoSoporteOrdenes(idLocal, idTipoOrden, idOrdenOriginal); //tblDctosOrdenes      	
       	tblDctosRepoDbaquamovil.ingresaAjusteDctoSoporteDctos(idLocal, idTipoOrden, idOrdenOriginal, idDcto); //tblDctos
       	
        idDctoNew = tblDctosServiceDbaquamovil.obtenerIdDctoNew(idLocal, idTipoOrden, idOrdenOriginal, idDcto);
        idTipoOrdenNew = tblDctosServiceDbaquamovil.obtenerIdTipoOrdenNew(idLocal, idTipoOrden, idOrdenOriginal, idDcto);

            break;
        case "webcomercial":	  	        	 	        	 
       	 System.out.println("Ingresò a webcomercial");
       	 
       	Integer idOrdenOriginalComercial = tblDctosServiceTicmov_invercolok.obtenerIdOrden(idLocal, idTipoOrden, idDcto);
       	System.out.println("idOrdenOriginalComercial es " + idOrdenOriginalComercial);
       	
       	tblDctosRepoTicmov_invercolok.ingresaAjusteDctoSoporteDetalle(idLocal, idTipoOrden, idOrdenOriginalComercial); //tblDctosOrdenesDetalle 
       	System.out.println("insert tblDctosOrdenesDetalle");
       	tblDctosRepoTicmov_invercolok.ingresaAjusteDctoSoporteOrdenes(idLocal, idTipoOrden, idOrdenOriginalComercial); //tblDctosOrdenes 
       	System.out.println("insert tblDctosOrdenes");
       	tblDctosRepoTicmov_invercolok.ingresaAjusteDctoSoporteDctos(idLocal, idTipoOrden, idOrdenOriginalComercial, idDcto); //tblDctos
       	System.out.println("insert tblDctos");

       	idDctoNew = tblDctosServiceTicmov_invercolok.obtenerIdDctoNew(idLocal, idTipoOrden, idOrdenOriginalComercial, idDcto);
        idTipoOrdenNew = tblDctosServiceTicmov_invercolok.obtenerIdTipoOrdenNew(idLocal, idTipoOrden, idOrdenOriginalComercial, idDcto);
       	 
            break;
        case "webpos":  	        	 	   
       	 System.out.println("Ingresò a webpos");	     
       	 
       	Integer idOrdenOriginalWebPos = tblDctosServiceWp_ami.obtenerIdOrden(idLocal, idTipoOrden, idDcto);
       	System.out.println("idOrdenOriginalWebPos es " + idOrdenOriginalWebPos);
       	
       	tblDctosRepoWp_ami.ingresaAjusteDctoSoporteDetalle(idLocal, idTipoOrden, idOrdenOriginalWebPos); //tblDctosOrdenesDetalle
       	tblDctosRepoWp_ami.ingresaAjusteDctoSoporteOrdenes(idLocal, idTipoOrden, idOrdenOriginalWebPos); //tblDctosOrdenes 
       	tblDctosRepoWp_ami.ingresaAjusteDctoSoporteDctos(idLocal, idTipoOrden, idOrdenOriginalWebPos, idDcto); //tblDctos
       	
       	idDctoNew = tblDctosServiceWp_ami.obtenerIdDctoNew(idLocal, idTipoOrden, idOrdenOriginalWebPos, idDcto);
        idTipoOrdenNew = tblDctosServiceWp_ami.obtenerIdTipoOrdenNew(idLocal, idTipoOrden, idOrdenOriginalWebPos, idDcto);

           
            break;
        default:
            System.err.println("Sistema desconocido: " + getSistema());
          }
		 
		//-----------------------------------------------------------------------------------------------------------------------------------------------------    
        
        
        
        
		 System.err.println("idTipoOrdenNew es-> " + idTipoOrdenNew);
		 System.err.println("idDctoNew es-> " + idDctoNew);
        

        //
        List<TblDctosDTO> listaDctoArrOriginal = null;  
        List<TblDctosDTO> listaDctoArr = null;   
        List<TblLocalesDTO> InfoLocal = null; //fachadaLocalBean
        
      //REDIRECCION BASE DE DATOS 
			 switch (getSistema().toLowerCase()) {
	         case "marketing":	  	        	 
	        	 System.out.println("Ingresò a marketing");
	        	 listaDctoArrOriginal = tblDctosServiceDbaquamovil.obtenerDctoOriginal(idLocal, idTipoOrden, idDcto);
	        	 listaDctoArr = tblDctosServiceDbaquamovil.listaDocumentoSoporteFCH(idLocal, idTipoOrdenNew, indicador, idDctoNew);
	        	 InfoLocal = tblLocalesServiceDbaquamovil.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webcomercial":	  	        	 	        	 
	        	 System.out.println("Ingresò a webcomercial");
	        	 listaDctoArrOriginal = tblDctosServiceTicmov_invercolok.obtenerDctoOriginal(idLocal, idTipoOrden, idDcto);
	        	 listaDctoArr = tblDctosServiceTicmov_invercolok.listaDocumentoSoporteFCH(idLocal, idTipoOrdenNew, indicador, idDctoNew);
	        	 InfoLocal = tblLocalesServiceTicmov_invercolok.listaLocalFCH(idLocal);
	        	 
	             break;
	         case "webpos":  	        	 	   
	        	 System.out.println("Ingresò a webpos");	
	        	 listaDctoArrOriginal = tblDctosServiceWp_ami.obtenerDctoOriginal(idLocal, idTipoOrden, idDcto);
	        	 listaDctoArr = tblDctosServiceWp_ami.listaDocumentoSoporteFCH(idLocal, idTipoOrdenNew, indicador, idDctoNew);
	        	 InfoLocal = tblLocalesServiceWp_ami.listaLocalFCH(idLocal);
	            
	             break;
	         default:
	             System.err.println("Sistema desconocido: " + getSistema());
	           }
			 

			 System.out.println("listaDctoArr es : " + listaDctoArr);
			 
			    String IdSoftwareNEDian = "";
			    Integer Id = 0;
			    String TestID = "0";
			    Integer PinSw = 0;
			    String razonSocial = "";
			    String direccion = "";
			    String telefono = "";
			    String email = "";
			    String nitNE = "";
			 
			 for (TblLocalesDTO local : InfoLocal) {
				 
				 IdSoftwareNEDian = local.getIdSoftwareNEDian();
				 Id = local.getId();
				 TestID = local.getTestID();
				 PinSw = local.getPinSw();
				 razonSocial = local.getRazonSocial();
				 direccion = local.getDireccion();
				 telefono = local.getTelefono();
				 email = local.getEmail();
				 nitNE = local.getNitNE();
				 
			 }
			 
			 
			 if (listaDctoArr == null || listaDctoArr.isEmpty()) {
				    System.err.println("listaDocumentoSoporteFCH es null o vacía");
				    this.setJson(null);
				    return;
				}
			 
			 
			 String cudsOriginal = "";
			 String fechaDctoOriginal = "";
			 
			 for(TblDctosDTO dctoOriginal : listaDctoArrOriginal) {
				 
				 cudsOriginal = dctoOriginal.getCufe();
				 fechaDctoOriginal = dctoOriginal.getFechaDcto();
			 }
			 
			 
			 
	

        //
		org.json.JSONObject objDcto = new org.json.JSONObject();

        try {

            //
            org.json.JSONObject objEnvironment = new org.json.JSONObject();
            org.json.JSONObject objXml_sequence_number = new org.json.JSONObject();
            org.json.JSONObject objGeneral_information = new org.json.JSONObject();

            org.json.JSONArray arrText = new org.json.JSONArray();
            org.json.JSONObject objText = new org.json.JSONObject();

            org.json.JSONObject objEmployer = new org.json.JSONObject();
            org.json.JSONObject objEmployee = new org.json.JSONObject();
            org.json.JSONObject objPeriod = new org.json.JSONObject();
            org.json.JSONObject objPayment = new org.json.JSONObject();

            //
            org.json.JSONArray arrPayment_dates = new org.json.JSONArray();
            org.json.JSONObject objPayment_dates = new org.json.JSONObject();

            org.json.JSONObject objAccrued = new org.json.JSONObject();
            org.json.JSONObject objEarn_basic = new org.json.JSONObject();
            org.json.JSONObject objTransports = new org.json.JSONObject();
            org.json.JSONArray arrTransports = new org.json.JSONArray();

            org.json.JSONObject objPrimas = new org.json.JSONObject();

            org.json.JSONObject objHoraExtraDiurna25 = new org.json.JSONObject();
            org.json.JSONObject objHoraExtraNocturna75 = new org.json.JSONObject();
            org.json.JSONObject objHoraRecargoNocturna35 = new org.json.JSONObject();
            org.json.JSONObject objSunday_and_holiday_daily_overtime = new org.json.JSONObject();
            org.json.JSONObject objDaily_surcharge_hours_on_sundays_and_holidays = new org.json.JSONObject();
            org.json.JSONObject objSunday_night_overtime_and_holidays = new org.json.JSONObject();
            org.json.JSONObject objSunday_and_holidays_night_surcharge_hours = new org.json.JSONObject();
            org.json.JSONObject objVacation = new org.json.JSONObject();
            org.json.JSONObject objLayoffs = new org.json.JSONObject();
            org.json.JSONObject objIncapacities = new org.json.JSONObject();
            org.json.JSONObject objLicensings = new org.json.JSONObject();
            org.json.JSONObject objBonuses = new org.json.JSONObject();
            org.json.JSONObject objAssistances = new org.json.JSONObject();
            org.json.JSONObject objLegal_strikes = new org.json.JSONObject();
            org.json.JSONObject objOther_concepts = new org.json.JSONObject();
            org.json.JSONObject objCompensations = new org.json.JSONObject();
            org.json.JSONObject objVouchers = new org.json.JSONObject();
            org.json.JSONObject objCommissions = new org.json.JSONObject();
            org.json.JSONObject objThird_party_payments = new org.json.JSONObject();
            org.json.JSONObject objAdvances = new org.json.JSONObject();
            org.json.JSONObject objEndowment = new org.json.JSONObject();
            org.json.JSONObject objSustainment_support = new org.json.JSONObject();
            org.json.JSONObject objTelecommuting = new org.json.JSONObject();
            org.json.JSONObject objCompany_withdrawal_bonus = new org.json.JSONObject();
            org.json.JSONObject objCompensation = new org.json.JSONObject();
            org.json.JSONObject objRefund = new org.json.JSONObject();

            org.json.JSONArray arrHoraExtraDiurna25 = new org.json.JSONArray();
            org.json.JSONArray arrHoraExtraNocturna75 = new org.json.JSONArray();
            org.json.JSONArray arrHoraRecargoNocturna35 = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holiday_daily_overtime = new org.json.JSONArray();
            org.json.JSONArray arrDaily_surcharge_hours_on_sundays_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_night_overtime_and_holidays = new org.json.JSONArray();
            org.json.JSONArray arrSunday_and_holidays_night_surcharge_hours = new org.json.JSONArray();
            org.json.JSONArray arrVacation = new org.json.JSONArray();
            org.json.JSONArray arrLayoffs = new org.json.JSONArray();
            org.json.JSONArray arrIncapacities = new org.json.JSONArray();
            org.json.JSONArray arrLicensings = new org.json.JSONArray();
            org.json.JSONArray arrBonuses = new org.json.JSONArray();
            org.json.JSONArray arrAssistances = new org.json.JSONArray();
            org.json.JSONArray arrLegal_strikes = new org.json.JSONArray();
            org.json.JSONArray arrOther_concepts = new org.json.JSONArray();
            org.json.JSONArray arrCompensations = new org.json.JSONArray();
            org.json.JSONArray arrVouchers = new org.json.JSONArray();
            org.json.JSONArray arrCommissions = new org.json.JSONArray();
            org.json.JSONArray arrThird_party_payments = new org.json.JSONArray();
            org.json.JSONArray arrAdvances = new org.json.JSONArray();
            org.json.JSONArray arrEndowment = new org.json.JSONArray();
            org.json.JSONArray arrSustainment_support = new org.json.JSONArray();
            org.json.JSONArray arrTelecommuting = new org.json.JSONArray();
            org.json.JSONArray arrCompany_withdrawal_bonus = new org.json.JSONArray();
            org.json.JSONArray arrCompensation = new org.json.JSONArray();
            org.json.JSONArray arrRefund = new org.json.JSONArray();

            //--
            org.json.JSONObject objDeduction = new org.json.JSONObject();
            org.json.JSONObject objHealth = new org.json.JSONObject();
            org.json.JSONObject objPension_fund = new org.json.JSONObject();
            org.json.JSONObject objPension_security_fund = new org.json.JSONObject();
            org.json.JSONObject objOther_deductions = new org.json.JSONObject();
            org.json.JSONObject objTax_lien = new org.json.JSONObject();
            org.json.JSONObject objVoluntary_pension = new org.json.JSONObject();

            org.json.JSONArray arrOther_deductions = new org.json.JSONArray();

            //
            
            double totalDeducciones = 0.0;
            double totalDevengado = 0.0;
            
            
            DecimalFormat Sf2 = new DecimalFormat("############.00");
            
            
            //JSON ORGANIZADO 
            
            xBandera = 1;
            for (TblDctosDTO xDcto: listaDctoArr) {
            	
            	
            	String fechaDcto = xDcto.getFechaDcto();
            	String fechaDctoCorta =  fechaDcto.substring(0, 4) + "-" + fechaDcto.substring(5, 7) + "-" + fechaDcto.substring(8, 10);
            	String fechaDctoOriginalCorta =  fechaDctoOriginal.substring(0, 4) + "-" + fechaDctoOriginal.substring(5, 7) + "-" + fechaDctoOriginal.substring(8, 10);
            	
            	 // Obtener la fecha actual
		        LocalDate fechaActual = LocalDate.now();

		        // Formatear la fecha como un String
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		        String strfechaActual = fechaActual.format(formatter);
		        
            	
            	//billing_reference
            	org.json.JSONObject objBilling_reference = new org.json.JSONObject();
            	
            	objBilling_reference.put("number", prefijo + idDcto.toString());
            	objBilling_reference.put("uuid", cudsOriginal);
            	objBilling_reference.put("issue_date", fechaDctoOriginalCorta);
            	
            	// Se setea al json principal                              
                objDcto.put("billing_reference", objBilling_reference);
            	
            	
            	
            	//
                objDcto.put("discrepancyresponsecode", 2);
                objDcto.put("discrepancyresponsedescription", "NOTA CREDITO DOCUMENTO SOPORTE");
                objDcto.put("notes", "SIN OBSERVACIONES");
                objDcto.put("prefix", "NDS");
                objDcto.put("number", idDctoNew);
                objDcto.put("type_document_id", type_document_id);
                objDcto.put("date", strfechaActual);
                objDcto.put("establishment_name", razonSocial);
                objDcto.put("establishment_address", direccion);
                objDcto.put("establishment_phone", getTelefonoValido(telefono));
                objDcto.put("establishment_municipality", Id);
          
                
                //seller
                org.json.JSONObject objSeller = new org.json.JSONObject();

              //REDIRECCION BASE DE DATOS 
    		 	 switch (getSistema().toLowerCase()) {
    	         case "marketing":	  	        	 
    	        	 String nit = xDcto.getCC_Nit();                    
    	        	 objSeller.put("identification_number", getNitValido(nit));
    	        	 objSeller.put("dv", getDV(nit));
    	        	 
    	             break;
    	         case "webcomercial":	  
    	        	 
    	        	 String idCliente = xDcto.getIdCliente();      	        	 
    	        	 objSeller.put("identification_number", getNitValido(idCliente));    
    	        	 objSeller.put("dv", getDV(idCliente));
    	        	 
    	             break;
    	         case "webpos":  	  
    	        	 
    	        	String idClienteWebPos = xDcto.getIdCliente();     	        	 
    	        	objSeller.put("identification_number", getNitValido(idClienteWebPos));  
    	        	objSeller.put("dv", getDV(idClienteWebPos));
    	        	
    	             break;
    	         default:
    	             System.err.println("Sistema desconocido: " + getSistema());
    	           }

                objSeller.put("name", xDcto.getNombreTercero());
                objSeller.put("phone", getTelefonoValido(xDcto.getTelefonoFijo()));
                objSeller.put("address", xDcto.getDireccionTercero());
                objSeller.put("email",    getEmailValido(xDcto.getEmail()));
                objSeller.put("merchant_registration", "no tiene");
                objSeller.put("postal_zone_code", 660001);
                objSeller.put("type_document_identification_id", 3);
                
               //WEBCOMERCIAL Y WEBPOS
                if (getSistema().toLowerCase().equals("webcomercial") || getSistema().toLowerCase().equals("webpos")) {
                 objSeller.put("type_regime_id", 1);
                 objSeller.put("type_organization_id", xIdPersona_natural);              	
                	
                }
                
                //MARKETING
                if (getSistema().toLowerCase().equals("marketing") ) {

                 objSeller.put("type_regime_id", 2);
                 objSeller.put("type_organization_id", xIdPersona_natural);
               	
               }
                
               objSeller.put("municipality_id", Id);
               objSeller.put("type_liability_id", 117);
               
               // Se setea al json principal                              
               objDcto.put("seller", objSeller);
               
               
               //tax_totals
               org.json.JSONObject objtax_totals = new org.json.JSONObject();
               org.json.JSONArray arrtax_totals = new org.json.JSONArray();               
               
               objtax_totals.put("tax_id", xTax_id);
               objtax_totals.put("tax_amount","0.00");
               objtax_totals.put("percent", "0.00");
               objtax_totals.put("taxable_amount", xDcto.getVrBase());
               
               arrtax_totals.put(objtax_totals);
               
               //Agrega al JSON general
               objDcto.put("tax_totals", arrtax_totals);
               
               
               //allowance_charges
               org.json.JSONObject objAllowance_charges= new org.json.JSONObject();
               org.json.JSONArray arrAllowance_charges = new org.json.JSONArray();  
               
               objAllowance_charges.put("discount_id", 1);
               objAllowance_charges.put("charge_indicator", false);
               objAllowance_charges.put("allowance_charge_reason", "DESCUENTO GENERAL");
               objAllowance_charges.put("amount", "0.00");
               objAllowance_charges.put("base_amount", "200.00");
               
               arrAllowance_charges.put(objAllowance_charges);
               
               //Agrega al JSON general
               objDcto.put("allowance_charges", arrAllowance_charges);
               
               
               
               
               //legal_monetary_totals
               org.json.JSONObject objTotals = new org.json.JSONObject();
               
               objTotals.put("line_extension_amount", xDcto.getVrBase());
               objTotals.put("tax_exclusive_amount", xDcto.getVrBase());
               objTotals.put("tax_inclusive_amount", xDcto.getVrBase());
               objTotals.put("allowance_total_amount", "0.00");
               objTotals.put("charge_total_amount", "0.00");
               objTotals.put("payable_amount", xDcto.getVrBase());

               //
               objDcto.put("legal_monetary_totals", objTotals);
               
               
               
               //credit_note_lines
               org.json.JSONObject objCredit_note_lines= new org.json.JSONObject();
               org.json.JSONArray arrCredit_note_lines = new org.json.JSONArray();  
               
               
               objCredit_note_lines.put("unit_measure_id", 70);
               objCredit_note_lines.put("invoiced_quantity", "1");
               objCredit_note_lines.put("line_extension_amount", xDcto.getVrBase());
               objCredit_note_lines.put("free_of_charge_indicator", false);
               
               //allowance_charges
               org.json.JSONObject objAllowance_charges_Credit_note_lines= new org.json.JSONObject();
               org.json.JSONArray arrAllowance_charges_Credit_note_lines= new org.json.JSONArray(); 
               
               objAllowance_charges_Credit_note_lines.put("charge_indicator", false);
               objAllowance_charges_Credit_note_lines.put("allowance_charge_reason", "DESCUENTO GENERAL");
               objAllowance_charges_Credit_note_lines.put("amount", "0.00");
               objAllowance_charges_Credit_note_lines.put("base_amount", "200.00");
               
               arrAllowance_charges_Credit_note_lines.put(objAllowance_charges_Credit_note_lines);
               
               //Se agrega al bojeto Credit_note_lines
               objCredit_note_lines.put("allowance_charges", arrAllowance_charges_Credit_note_lines);
               
               
               //tax_totals
               org.json.JSONObject objTax_totals_Credit_note_lines= new org.json.JSONObject();
               org.json.JSONArray arrTax_totals_Credit_note_lines= new org.json.JSONArray(); 
                             
               objTax_totals_Credit_note_lines.put("tax_id", 1);
               objTax_totals_Credit_note_lines.put("tax_amount", "0.00");
               objTax_totals_Credit_note_lines.put("taxable_amount", xDcto.getVrBase());
               objTax_totals_Credit_note_lines.put("percent", "0.00");
               
               arrTax_totals_Credit_note_lines.put(objTax_totals_Credit_note_lines);
               
               //Se agrega al bojeto Credit_note_lines
               objCredit_note_lines.put("tax_totals", arrTax_totals_Credit_note_lines);
               
               
               
               objCredit_note_lines.put("description", xDcto.getNombreTipoOrden());
               objCredit_note_lines.put("code", "601");
               objCredit_note_lines.put("brandname", xDcto.getNombreTipoOrden());
               objCredit_note_lines.put("modelname", "601");
               objCredit_note_lines.put("type_item_identification_id", 4);
               objCredit_note_lines.put("price_amount", xDcto.getVrBase());
               objCredit_note_lines.put("base_quantity", "1");
               
               arrCredit_note_lines.put(objCredit_note_lines);
               
               //Agrega al JSON general
               objDcto.put("credit_note_lines", arrCredit_note_lines);
               
               
               
               
               
//               //invoice_lines
//               org.json.JSONArray arrInvoice_lines = new org.json.JSONArray();
//               org.json.JSONObject objInvoice_lines = new org.json.JSONObject();
//               
//               objInvoice_lines.put("unit_measure_id", 642);
//           	   objInvoice_lines.put("invoiced_quantity", "1.00");
//               objInvoice_lines.put("line_extension_amount",  xDcto.getVrBase());
//               objInvoice_lines.put("free_of_charge_indicator", false);
//               
//               //tax_totals dentro de invoice_lines
//               org.json.JSONArray arrTax_totals_lines = new org.json.JSONArray();
//               org.json.JSONObject objtax_totals_lines = new org.json.JSONObject();
//
//               objtax_totals_lines.put("tax_id", xTax_id);
//               objtax_totals_lines.put("tax_amount", "0.00");
//               objtax_totals_lines.put("percent", "0.00");
//               objtax_totals_lines.put("taxable_amount", xDcto.getVrBase());
//               arrTax_totals_lines.put(objtax_totals_lines);
//
//           	   objInvoice_lines.put("tax_totals", arrTax_totals_lines);              
//               
//               objInvoice_lines.put("description", xDcto.getNombreTipoOrden());
//               objInvoice_lines.put("notes", "");
//               objInvoice_lines.put("code", "601");
//               objInvoice_lines.put("type_item_identification_id", 3);
//               objInvoice_lines.put("price_amount", xDcto.getVrBase());
//               objInvoice_lines.put("base_quantity", "1.00");
//               objInvoice_lines.put("type_generation_transmition_id", 1);
//               objInvoice_lines.put("start_date", fechaDctoCorta);
//
//               arrInvoice_lines.put(objInvoice_lines);
//             
//               //Agrega al JSON general
//               objDcto.put("invoice_lines", arrInvoice_lines);
//               
//               
//               //customer
//               org.json.JSONObject objCustomer = new org.json.JSONObject();
//               
//               
//               objCustomer.put("municipality_id", Id);
//               objCustomer.put("address", xDcto.getDireccionTercero());
//               objCustomer.put("identification_number", xDcto.getDireccionTercero());
//               
//                 //REDIRECCION BASE DE DATOS 
//     		 	 switch (getSistema().toLowerCase()) {
//     	         case "marketing":	  	        	 
//     	        	 String nit = xDcto.getCC_Nit();                    
//     	        	objCustomer.put("identification_number", getNitValido(nit));
//     	        	 
//     	             break;
//     	         case "webcomercial":	  
//     	        	 
//     	        	 String idCliente = xDcto.getIdCliente();      	        	 
//     	        	objCustomer.put("identification_number", getNitValido(idCliente));        	 	        	        	        	
//     	        	 
//     	             break;
//     	         case "webpos":  	  
//     	        	 
//     	        	String idClienteWebPos = xDcto.getIdCliente();     	        	 
//     	        	objCustomer.put("identification_number", getNitValido(idClienteWebPos));    	 
//     	        	
//     	             break;
//     	         default:
//     	             System.err.println("Sistema desconocido: " + getSistema());
//     	           }
//     		 	 
//     		 	objCustomer.put("name", xDcto.getNombreTercero());
//     		 	objCustomer.put("email", xDcto.getEmail());
//                

            	
            	
            }


            System.out.println(objDcto.toString());
        } catch (Exception ex) {
        	
        	ex.printStackTrace(); // imprime todo el stacktrace en consola
            // o si quieres algo más controlado:
            System.out.println("Error: " + ex.getMessage());
        }

        try {
            for (int count = 0; count < 10; count++) {
                Thread.sleep(400);
                System.out.println("En ApiNETask el recuento es " + count);
            }
        } catch (InterruptedException exc) {
            System.out.println("ApiNETask interrumpudo.");
        } finally {

            

        	if (objDcto != null) {
        	    this.setJson(objDcto.toString());
        	    System.out.println(objDcto.toString());
        	} else {
        	    this.setJson(null);  // o "{}"
        	    System.out.println("No se generó JSON porque no se encontró información válida.");
        	}


            //
            System.out.println("ApiFETask terminado.");

        }
    }

    public Integer getIdDcto() {
        return idDcto;
    }

    public void setIdDcto(Integer idDcto) {
        this.idDcto = idDcto;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public Integer getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(Integer idLocal) {
        this.idLocal = idLocal;
    }

    public Integer getIdTipoOrden() {
        return idTipoOrden;
    }

    public void setIdTipoOrden(Integer idTipoOrden) {
        this.idTipoOrden = idTipoOrden;
    }

    public Integer getIndicador() {
        return indicador;
    }

    public void setIndicador(Integer indicador) {
        this.indicador = indicador;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }
    
    public String getNombreLocal() {
		return nombreLocal;
	}

	public void setNombreLocal(String nombreLocal) {
		this.nombreLocal = nombreLocal;
	}

	
	public String getDireccionLocal() {
		return direccionLocal;
	}

	public void setDireccionLocal(String direccionLocal) {
		this.direccionLocal = direccionLocal;
	}
	
	public String getTelefonoLocal() {
		return telefonoLocal;
	}

	public void setTelefonoLocal(String telefonoLocal) {
		this.telefonoLocal = telefonoLocal;
	}

	public String getCiudadLocal() {
		return ciudadLocal;
	}

	public void setCiudadLocal(String ciudadLocal) {
		this.ciudadLocal = ciudadLocal;
	}

	public String getEmailLocal() {
		return emailLocal;
	}

	public void setEmailLocal(String emailLocal) {
		this.emailLocal = emailLocal;
	}
	
	public String getPrefijo() {
		return prefijo;
	}

	public void setPrefijo(String prefijo) {
		this.prefijo = prefijo;
	}
	
	public Integer getIdApiFinancia() {
		return idApiFinancia;
	}

	public void setIdApiFinancia(Integer idApiFinancia) {
		this.idApiFinancia = idApiFinancia;
	}
	
	private String getNitValido(String nit) {
	    if (nit == null || nit.trim().isEmpty()) {
	        return "99999";
	    }

	    nit = nit.trim();

	    if (nit.matches("^\\d+-\\d+$")) {
	        // Tiene guion, tomar la parte antes del guion
	        String[] partes = nit.split("-");
	        String parteNumerica = partes[0];
	        if (parteNumerica.length() < 5) {
	            return "99999";
	        } else {
	            return parteNumerica;
	        }
	    } 
	    else if (nit.matches("^\\d+$")) {
	        // Solo números
	        if (nit.length() < 5) {
	            return "99999";
	        } else {
	            return nit;
	        }
	    } 
	    else {
	        // Formato no válido
	        return "99999";
	    }
	}
	
	
	private String getTelefonoValido(String telefono) {
	    if (telefono == null || telefono.trim().isEmpty()) {
	        return "1111111";
	    }

	    telefono = telefono.trim();

	    if (telefono.matches("^\\d+-\\d+$")) {
	        // Tiene guion, tomar la parte antes del guion
	        String[] partes = telefono.split("-");
	        String parteNumerica = partes[0];
	        if (parteNumerica.length() < 5) {
	            return "1111111";
	        } else {
	            return parteNumerica;
	        }
	    } 
	    else if (telefono.matches("^\\d+$")) {
	        // Solo números
	        if (telefono.length() < 5) {
	            return "1111111";
	        } else {
	            return telefono;
	        }
	    } 
	    else {
	        // Formato no válido
	        return "1111111";
	    }
	}
	
	
	 public int getDV(String idCliente) {

	        //
	        String nit = idCliente;

	        int digito = 0, acum = 0, residuo = 0;
	        char[] nit_array = nit.toCharArray();
	        int[] primos = {3, 7, 13, 17, 19, 23, 29, 37, 41, 43, 47, 53, 39, 67, 71};
	        int max = nit_array.length;

	        //
	        for (int i = 0; i < nit.length(); i++) {
	            acum += Integer.parseInt(String.valueOf(nit_array[max - 1])) * primos[i];
	            max--;
	        }

	        //
	        residuo = acum % 11;

	        //
	        if (residuo > 1) {
	            digito = 11 - residuo;
	        } else {
	            digito = residuo;
	        }
	        return digito;
	    }
	 
	 
		private String getEmailValido(String email) {
			
			
		    if (email == null || email.trim().isEmpty()) {
		        return "notieneEmail@hotmail.com";
		    }else {
		    	
		    	return email;
		    	
		    }


		}

}
