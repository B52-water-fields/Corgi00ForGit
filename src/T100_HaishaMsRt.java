import java.util.ArrayList;

public class T100_HaishaMsRt{
	static final int ColDeliWHCD				=  0;
	static final int ColDeliWHName				=  1;
	static final int ColHaishaNo				=  2;
	static final int ColPlanDate				=  3;
	static final int ColShipDate				=  4;
	static final int ColSPPlanDate				=  5;
	static final int ColSPDate					=  6;
	static final int ColTotalWeight			=  7;
	static final int ColTotalSize				=  8;
	static final int ColTotalQty				=  9;
	static final int ColDeliveryTypeCd			= 10;
	static final int ColDeliTypeName			= 11;
	static final int ColDeliveryTypeCd02		= 12;
	static final int ColDeliTypeName02			= 13;
	static final int ColDeliveryTypeCd03		= 14;
	static final int ColDeliTypeName03			= 15;
	static final int ColDeliveryTypeCd04		= 16;
	static final int ColDeliTypeName04			= 17;
	static final int ColDeliveryTypeCd05		= 18;
	static final int ColDeliTypeName05			= 19;
	static final int ColDeliCompCd				= 20;
	static final int ColDeliCompName			= 21;
	static final int ColShippingCompanyName01	= 22;
	static final int ColShippingCompanyName02	= 23;
	static final int ColShippingCompanyName03	= 24;
	static final int ColCarCd					= 25;
	static final int ColCarName					= 26;
	static final int ColCarName01				= 27;
	static final int ColCarName02				= 28;
	static final int ColCarName03				= 29;
	static final int ColDriverCd				= 30;
	static final int ColDriverName				= 31;
	static final int ColUserName01				= 32;
	static final int ColUserName02				= 33;
	static final int ColUserName03				= 34;
	static final int ColStatus					= 35;
	static final int ColTaxFg					= 36;
	static final int ColTaxRate					= 37;
	static final int ColDeliPay					= 38;
	static final int ColAddDeliPay01			= 39;
	static final int ColAddDeliPay02			= 40;
	static final int ColAddDeliPay03			= 41;
	static final int ColHaighWayPay01			= 42;
	static final int ColHaighWayPay02			= 43;
	static final int ColConsumptionTax			= 44;
	static final int ColWithOutTaxTotal		= 45;
	static final int ColTotalPay				= 46;
	static final int ColPayFixFG				= 47;
	static final int ColPayFixDate				= 48;
	static final int ColInvoiceStatus			= 49;
	static final int ColChildrenFG				= 50;
	static final int ColParentHaishaNo			= 51;
	static final int ColMs_DeliWHCD			= 52;
	static final int ColMs_HaishaNo			= 53;
	static final int ColMs_BinNo				= 54;
	static final int ColMs_MsNo					= 55;
	static final int ColMs_InvoiceWHCD			= 56;
	static final int ColInvoiceWHName			= 57;
	static final int ColMs_cl_cd				= 58;
	static final int ColMs_OkuriNo				= 59;
	static final int ColNiokuriCd				= 60;
	static final int ColNiokuriDepartmentCd	= 61;
	static final int ColNiokuriName01			= 62;
	static final int ColNiokuriName02			= 63;
	static final int ColNiokuriName03			= 64;
	static final int ColNiokuriPost			= 65;
	static final int ColNiokuriAdd01			= 66;
	static final int ColNiokuriAdd02			= 67;
	static final int ColNiokuriAdd03			= 68;
	static final int ColNioKuriTel				= 69;
	static final int ColNioKuriFax				= 70;
	static final int ColNioKuriMail			= 71;
	static final int ColNiokuriMunicCd			= 72;
	static final int ColDeliCd					= 73;
	static final int ColClDeliCd				= 74;
	static final int ColDeliDepartmentCd		= 75;
	static final int ColDeliName01				= 76;
	static final int ColDeliName02				= 77;
	static final int ColDeliName03				= 78;
	static final int ColDeliPost				= 79;
	static final int ColDeliAdd01				= 80;
	static final int ColDeliAdd02				= 81;
	static final int ColDeliAdd03				= 82;
	static final int ColDeliTel					= 83;
	static final int ColDeliFax					= 84;
	static final int ColDeliMail				= 85;
	static final int ColDeliMunicCd			= 86;
	static final int ColMs_Status				= 87;
	static final int ColMs_FG01					= 88;
	static final int ColMs_FG02					= 89;
	static final int ColMs_FG03					= 90;
	static final int ColMs_FG04					= 91;
	static final int ColMs_FG05					= 92;
	static final int ColMs_Com01				= 93;
	static final int ColMs_Com02				= 94;
	static final int ColMs_Com03				= 95;
	static final int ColMs_Com04				= 96;
	static final int ColMs_Com05				= 97;
	static final int ColMs_EntryDate			= 98;
	static final int ColMs_UpdateDate			= 99;
	static final int ColMs_EntryUser			=100;
	static final int ColMs_UpdateUser			=101;
	
	static final int ColSearchDeliWHCD					=  0;
	static final int ColSearchDeliWHName 				=  1;
	static final int ColSearchHaishaNo 				=  2;
	static final int ColSearchPlanDateStr 				=  3;
	static final int ColSearchPlanDateEnd 				=  4;
	static final int ColSearchShipDateStr 				=  5;
	static final int ColSearchShipDateEnd 				=  6;
	static final int ColSearchSPPlanDateStr 			=  7;
	static final int ColSearchSPPlanDateEnd 			=  8;
	static final int ColSearchSPDateStr 				=  9;
	static final int ColSearchSPDateEnd 				= 10;
	static final int ColSearchotalWeightMin 			= 11;
	static final int ColSearchotalWeightMax 			= 12;
	static final int ColSearchTotalSizeMin 			= 13;
	static final int ColSearchTotalSizeMax 			= 14;
	static final int ColSearchTotalQtyMin 				= 15;
	static final int ColSearchTotalQtyMax 				= 16;
	static final int ColSearchDeliveryTypeCd 			= 17;
	static final int ColSearchDeliTypeName 			= 18;
	static final int ColSearchDeliveryTypeCd02 		= 19;
	static final int ColSearchDeliTypeName02 			= 20;
	static final int ColSearchDeliveryTypeCd03 		= 21;
	static final int ColSearchDeliTypeName03 			= 22;
	static final int ColSearchDeliveryTypeCd04 		= 23;
	static final int ColSearchDeliTypeName04 			= 24;
	static final int ColSearchDeliveryTypeCd05 		= 25;
	static final int ColSearchDeliTypeName05 			= 26;
	static final int ColSearchDeliCompCd 				= 27;
	static final int ColSearchDeliCompName 			= 28;
	static final int ColSearchCarCd 					= 29;
	static final int ColSearchCarName 					= 30;
	static final int ColSearchDriverCd 				= 31;
	static final int ColSearchDriverName 				= 32;
	static final int ColSearchStatus 					= 33;
	static final int ColSearchTaxFg 					= 34;
	static final int ColSearchTaxRate 					= 35;
	static final int ColSearchDeliPayMin 				= 36;
	static final int ColSearchDeliPayMax 				= 37;
	static final int ColSearchAddDeliPay01Min 		= 38;
	static final int ColSearchAddDeliPay01Max 		= 39;
	static final int ColSearchAddDeliPay02Min 		= 40;
	static final int ColSearchAddDeliPay02Max 		= 41;
	static final int ColSearchAddDeliPay03Min 		= 42;
	static final int ColSearchAddDeliPay03Max 		= 43;
	static final int ColSearchHaighWayPay01Min 		= 44;
	static final int ColSearchHaighWayPay01Max 		= 45;
	static final int ColSearchHaighWayPay02Min 		= 46;
	static final int ColSearchHaighWayPay02Max 		= 47;
	static final int ColSearchConsumptionTaxMin 		= 48;
	static final int ColSearchConsumptionTaxMax 		= 49;
	static final int ColSearchWithOutTaxTotalMin 		= 50;
	static final int ColSearchWithOutTaxTotalMax 		= 51;
	static final int ColSearchTotalPayMin 				= 52;
	static final int ColSearchTotalPayMax 				= 53;
	static final int ColSearchPayFixFG 				= 54;
	static final int ColSearchPayFixDateStr 			= 55;
	static final int ColSearchPayFixDateEnd 			= 56;
	static final int ColSearchInvoiceStatus 			= 57;
	static final int ColSearchChildrenFG 				= 58;
	static final int ColSearchParentHaishaNo 			= 59;
	static final int ColSearchMs_DeliWHCD 				= 60;
	static final int ColSearchMs_HaishaNo 				= 61;
	static final int ColSearchMs_BinNoMin 				= 62;
	static final int ColSearchMs_BinNoMax 				= 63;
	static final int ColSearchMs_MsNoMin 				= 64;
	static final int ColSearchMs_MsNoMax 				= 65;
	static final int ColSearchMs_InvoiceWHCD 			= 66;
	static final int ColSearchMs_InvoiceWHName 		= 67;
	static final int ColSearchMs_cl_cd 				= 68;
	static final int ColSearchMs_OkuriNo 				= 69;
	static final int ColSearchNiokuriCd 				= 70;
	static final int ColSearchNiokuriDepartmentCd 	= 71;
	static final int ColSearchNiokuriName 				= 72;
	static final int ColSearchNiokuriPost 				= 73;
	static final int ColSearchNiokuriAdd 				= 74;
	static final int ColSearchNioKuriTel 				= 75;
	static final int ColSearchNioKuriFax 				= 76;
	static final int ColSearchNioKuriMail 				= 77;
	static final int ColSearchNiokuriMunicCd 			= 78;
	static final int ColSearchDeliCd 					= 79;
	static final int ColSearchClDeliCd 				= 80;
	static final int ColSearchDeliDepartmentCd 		= 81;
	static final int ColSearchDeliName 				= 82;
	static final int ColSearchDeliPost 				= 83;
	static final int ColSearchDeliAdd 					= 84;
	static final int ColSearchDeliTel 					= 85;
	static final int ColSearchDeliFax 					= 86;
	static final int ColSearchDeliMail 				= 87;
	static final int ColSearchDeliMunicCd 				= 88;
	static final int ColSearchMs_Status 				= 89;
	static final int ColSearchMs_FG01 					= 90;
	static final int ColSearchMs_FG02 					= 91;
	static final int ColSearchMs_FG03 					= 92;
	static final int ColSearchMs_FG04 					= 93;
	static final int ColSearchMs_FG05 					= 94;
	static final int ColSearchMs_Com 					= 95;
	static final int ColSearchMs_Com01 				= 96;
	static final int ColSearchMs_Com02 				= 97;
	static final int ColSearchMs_Com03 				= 98;
	static final int ColSearchMs_Com04 				= 99;
	static final int ColSearchMs_Com05 				=100;
	static final int ColSearchMs_EntryDateStr 		=101;
	static final int ColSearchMs_EntryDateEnd 		=102;
	static final int ColSearchMs_UpdateDateStr 		=103;
	static final int ColSearchMs_UpdateDateEnd 		=104;
	static final int ColSearchMs_EntryUser 			=105;
	static final int ColSearchMs_UpdateUser 			=106;
	
	
	public static Object[][] RtHaishaMsRt(){
		Object[][] Rt = {
				 {"ColDeliWHCD"				,ColDeliWHCD				,"String"		,"配達倉庫CD"			,""	}
				,{"DeliWHName"				,ColDeliWHName				,"String"		,"配達倉庫名"			,""	}
				,{"HaishaNo"				,ColHaishaNo				,"String"		,"配車番号"				,""	}
				,{"PlanDate"				,ColPlanDate				,"Date"			,"出荷予定日"			,""	}
				,{"ShipDate"				,ColShipDate				,"DateTime"		,"出荷実績日"			,""	}
				,{"SPPlanDate"				,ColSPPlanDate				,"Date"			,"着日指定"				,""	}
				,{"SPDate"					,ColSPDate					,"DateTime"		,"着日実績"				,""	}
				,{"TotalWeight"				,ColTotalWeight			,"float"		,"荷物重量"				,""	}
				,{"TotalSize"				,ColTotalSize				,"float"		,"荷物サイズ"			,""	}
				,{"TotalQty"				,ColTotalQty				,"int"			,"個口数"				,""	}
				,{"DeliveryTypeCd"			,ColDeliveryTypeCd			,"String"		,"運送タイプ01"			,""	}
				,{"DeliTypeName"			,ColDeliTypeName			,"String"		,"運送タイプ名01"		,""	}
				,{"DeliveryTypeCd02"		,ColDeliveryTypeCd02		,"String"		,"運送タイプ02"			,""	}
				,{"DeliTypeName02"			,ColDeliTypeName02			,"String"		,"運送タイプ名02"		,""	}
				,{"DeliveryTypeCd03"		,ColDeliveryTypeCd03		,"String"		,"運送タイプ03"			,""	}
				,{"DeliTypeName03"			,ColDeliTypeName03			,"String"		,"運送タイプ名03"		,""	}
				,{"DeliveryTypeCd04"		,ColDeliveryTypeCd04		,"String"		,"運送タイプ04"			,""	}
				,{"DeliTypeName04"			,ColDeliTypeName04			,"String"		,"運送タイプ名04"		,""	}
				,{"DeliveryTypeCd05"		,ColDeliveryTypeCd05		,"String"		,"運送タイプ05"			,""	}
				,{"DeliTypeName05"			,ColDeliTypeName05			,"String"		,"運送タイプ名05"		,""	}
				,{"DeliCompCd"				,ColDeliCompCd				,"String"		,"配送_会社CD"			,""	}
				,{"DeliCompName"			,ColDeliCompName			,"String"		,"配送_会社名"			,""	}
				,{"ShippingCompanyName01"	,ColShippingCompanyName01	,"String"		,"運送会社表記名"		,""	}
				,{"ShippingCompanyName02"	,ColShippingCompanyName02	,"String"		,"運送会社正式名"		,""	}
				,{"ShippingCompanyName03"	,ColShippingCompanyName03	,"String"		,"運送会社略名"			,""	}
				,{"CarCd"					,ColCarCd					,"String"		,"車輛CD"				,""	}
				,{"CarName"					,ColCarName					,"String"		,"車輛名"				,""	}
				,{"CarName01"				,ColCarName01				,"String"		,"車輛表記名"			,""	}
				,{"CarName02"				,ColCarName02				,"String"		,"車輛正式名"			,""	}
				,{"CarName03"				,ColCarName03				,"String"		,"車輛略名"				,""	}
				,{"DriverCd"				,ColDriverCd				,"String"		,"乗務員CD"				,""	}
				,{"DriverName"				,ColDriverName				,"String"		,"乗務員名"				,""	}
				,{"UserName01"				,ColUserName01				,"String"		,"乗務員名1"				,""	}
				,{"UserName02"				,ColUserName02				,"String"		,"乗務員名2"				,""	}
				,{"UserName03"				,ColUserName03				,"String"		,"乗務員名3"				,""	}
				,{"Status"					,ColStatus					,"int"			,"状況"					,""	}
				,{"TaxFg"					,ColTaxFg					,"int"			,"税区分"				,""	}
				,{"TaxRate"					,ColTaxRate					,"int"			,"税率"					,""	}
				,{"DeliPay"					,ColDeliPay					,"int"			,"運賃"					,""	}
				,{"AddDeliPay01"			,ColAddDeliPay01			,"int"			,"付帯費用1"				,""	}
				,{"AddDeliPay02"			,ColAddDeliPay02			,"int"			,"付帯費用2"				,""	}
				,{"AddDeliPay03"			,ColAddDeliPay03			,"int"			,"付帯費用3"				,""	}
				,{"HaighWayPay01"			,ColHaighWayPay01			,"int"			,"実費精算分1（内税）"	,""	}
				,{"HaighWayPay02"			,ColHaighWayPay02			,"int"			,"実費精算分2（内税）"	,""	}
				,{"ConsumptionTax"			,ColConsumptionTax			,"int"			,"消費税"				,""	}
				,{"WithOutTaxTotal"			,ColWithOutTaxTotal			,"int"			,"税別合計金額"			,""	}
				,{"TotalPay"				,ColTotalPay				,"int"			,"税込請求額合計"		,""	}
				,{"PayFixFG"				,ColPayFixFG				,"int"			,"金額確定フラグ"		,""	}
				,{"PayFixDate"				,ColPayFixDate				,"DateTime"		,"金額確定日時"			,""	}
				,{"InvoiceStatus"			,ColInvoiceStatus			,"int"			,"支払通知ステータス"	,""	}
				,{"ChildrenFG"				,ColChildrenFG				,"int"			,"赤黒区分"				,""	}
				,{"ParentHaishaNo"			,ColParentHaishaNo			,"String"		,"親伝票番号"			,""	}
				,{"Ms_DeliWHCD"				,ColMs_DeliWHCD				,"String"		,"配達倉庫CD"			,"Key"	}
				,{"Ms_HaishaNo"				,ColMs_HaishaNo				,"String"		,"配車番号"				,"Key"	}
				,{"Ms_BinNo"				,ColMs_BinNo				,"int"			,"便番号"				,"Key"	}
				,{"Ms_MsNo"					,ColMs_MsNo					,"int"			,"明細番号"				,"Key"	}
				,{"Ms_InvoiceWHCD"			,ColMs_InvoiceWHCD			,"String"		,"請求倉庫CD"			,""		}
				,{"DeliWHName"				,ColInvoiceWHName			,"String"		,"請求倉庫名"			,""	}
				,{"Ms_cl_cd"				,ColMs_cl_cd				,"String"		,"荷主CD"				,""	}
				,{"Ms_OkuriNo"				,ColMs_OkuriNo				,"String"		,"送り状番号"			,""	}
				,{"NiokuriCd"				,ColNiokuriCd				,"String"		,"荷送人コード"			,""	}
				,{"NiokuriDepartmentCd"		,ColNiokuriDepartmentCd		,"String"		,"荷送人部署CD"			,""	}
				,{"NiokuriName01"			,ColNiokuriName01			,"String"		,"荷送人名01"			,""	}
				,{"NiokuriName02"			,ColNiokuriName02			,"String"		,"荷送人名02"			,""	}
				,{"NiokuriName03"			,ColNiokuriName03			,"String"		,"荷送人名03"			,""	}
				,{"NiokuriPost"				,ColNiokuriPost				,"String"		,"荷送人郵便番号"		,""	}
				,{"NiokuriAdd01"			,ColNiokuriAdd01			,"String"		,"荷送人住所01"			,""	}
				,{"NiokuriAdd02"			,ColNiokuriAdd02			,"String"		,"荷送人住所02"			,""	}
				,{"NiokuriAdd03"			,ColNiokuriAdd03			,"String"		,"荷送人住所03"			,""	}
				,{"NioKuriTel"				,ColNioKuriTel				,"String"		,"荷送人TEL"				,""	}
				,{"NioKuriFax"				,ColNioKuriFax				,"String"		,"荷送人FAX"				,""	}
				,{"NioKuriMail"				,ColNioKuriMail				,"String"		,"荷送人MAIL"			,""	}
				,{"NiokuriMunicCd"			,ColNiokuriMunicCd			,"String"		,"荷送人市区町村CD"		,""	}
				,{"DeliCd"					,ColDeliCd					,"String"		,"荷届先コード"			,""	}
				,{"ClDeliCd"				,ColClDeliCd				,"String"		,"荷主荷届先コード"		,""	}
				,{"DeliDepartmentCd"		,ColDeliDepartmentCd		,"String"		,"部署CD"				,""	}
				,{"DeliName01"				,ColDeliName01				,"String"		,"荷届先名01"			,""	}
				,{"DeliName02"				,ColDeliName02				,"String"		,"荷届先名02"			,""	}
				,{"DeliName03"				,ColDeliName03				,"String"		,"荷届先名03"			,""	}
				,{"DeliPost"				,ColDeliPost				,"String"		,"荷届先郵便番号"		,""	}
				,{"DeliAdd01"				,ColDeliAdd01				,"String"		,"荷届先住所01"			,""	}
				,{"DeliAdd02"				,ColDeliAdd02				,"String"		,"荷届先住所02"			,""	}
				,{"DeliAdd03"				,ColDeliAdd03				,"String"		,"荷届先住所03"			,""	}
				,{"DeliTel"					,ColDeliTel					,"String"		,"荷届先TEL"				,""	}
				,{"DeliFax"					,ColDeliFax					,"String"		,"荷届先FAX"				,""	}
				,{"DeliMail"				,ColDeliMail				,"String"		,"荷届先MAIL"			,""	}
				,{"DeliMunicCd"				,ColDeliMunicCd				,"String"		,"荷届先市区町村CD"		,""	}
				,{"Ms_Status"				,ColMs_Status				,"String"		,"配達状況"				,""	}
				,{"Ms_FG01"					,ColMs_FG01					,"int"			,"フラグ01"				,""	}
				,{"Ms_FG02"					,ColMs_FG02					,"int"			,"フラグ02"				,""	}
				,{"Ms_FG03"					,ColMs_FG03					,"int"			,"フラグ03"				,""	}
				,{"Ms_FG04"					,ColMs_FG04					,"int"			,"フラグ04"				,""	}
				,{"Ms_FG05"					,ColMs_FG05					,"int"			,"フラグ05"				,""	}
				,{"Ms_Com01"				,ColMs_Com01				,"String"		,"コメント01"			,""	}
				,{"Ms_Com02"				,ColMs_Com02				,"String"		,"コメント02"			,""	}
				,{"Ms_Com03"				,ColMs_Com03				,"String"		,"コメント03"			,""	}
				,{"Ms_Com04"				,ColMs_Com04				,"String"		,"コメント04"			,""	}
				,{"Ms_Com05"				,ColMs_Com05				,"String"		,"コメント05"			,""	}
				,{"Ms_EntryDate"			,ColMs_EntryDate			,"DateTime"		,"登録日時"				,""	}
				,{"Ms_UpdateDate"			,ColMs_UpdateDate			,"DateTime"		,"更新日時"				,""	}
				,{"Ms_EntryUser"			,ColMs_EntryUser			,"String"		,"登録者"				,""	}
				,{"Ms_UpdateUser"			,ColMs_UpdateUser			,"String"		,"更新者"				,""	}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
				 {"String"		,null	,"Exact"	,ColSearchDeliWHCD				,B100_DefaultVariable.SearchWhList					,"配達倉庫CD"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliWHName			,""													,"配達倉庫名"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchHaishaNo				,""													,"配車番号"				,""	}
				,{"Date"		,null	,"RangeStr"	,ColSearchPlanDateStr			,""													,"出荷予定日"			,"開始"	}
				,{"Date"		,null	,"RangeEnd"	,ColSearchPlanDateEnd			,""													,"出荷予定日"			,"終了"	}
				,{"Date"		,null	,"RangeStr"	,ColSearchShipDateStr			,""													,"出荷実績日"			,"開始"	}
				,{"Date"		,null	,"RangeEnd"	,ColSearchShipDateEnd			,""													,"出荷実績日"			,"終了"	}
				,{"Date"		,null	,"RangeStr"	,ColSearchSPPlanDateStr		,""													,"着日指定"				,"開始"	}
				,{"Date"		,null	,"RangeEnd"	,ColSearchSPPlanDateEnd		,""													,"着日指定"				,"終了"	}
				,{"Date"		,null	,"RangeStr"	,ColSearchSPDateStr			,""													,"着日実績"				,"開始"	}
				,{"Date"		,null	,"RangeEnd"	,ColSearchSPDateEnd			,""													,"着日実績"				,"終了"	}
				,{"Float"		,null	,"RangeMin"	,ColSearchotalWeightMin		,""													,"荷物重量"				,"最小"	}
				,{"Float"		,null	,"RangeMax"	,ColSearchotalWeightMax		,""													,"荷物重量"				,"最大"	}
				,{"Float"		,null	,"RangeMin"	,ColSearchTotalSizeMin			,""													,"荷物サイズ"			,"最小"	}
				,{"Float"		,null	,"RangeMax"	,ColSearchTotalSizeMax			,""													,"荷物サイズ"			,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchTotalQtyMin			,""													,"個口数"				,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchTotalQtyMax			,""													,"個口数"				,"最大"	}
				,{"String"		,null	,"Exact"	,ColSearchDeliveryTypeCd		,B100_DefaultVariable.SearchDeliveryType01			,"運送タイプ01"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTypeName			,""													,"運送タイプ名01"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliveryTypeCd02	,B100_DefaultVariable.SearchDeliveryType02			,"運送タイプ02"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTypeName02		,""													,"運送タイプ名02"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliveryTypeCd03	,B100_DefaultVariable.SearchDeliveryType03			,"運送タイプ03"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTypeName03		,""													,"運送タイプ名03"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliveryTypeCd04	,B100_DefaultVariable.SearchDeliveryType04			,"運送タイプ04"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTypeName04		,""													,"運送タイプ名04"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliveryTypeCd05	,B100_DefaultVariable.SearchDeliveryType05			,"運送タイプ05"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTypeName05		,""													,"運送タイプ名05"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliCompCd			,B100_DefaultVariable.SearchShippingCompanyList	,"配送_会社CD"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliCompName			,""													,"配送_会社名"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchCarCd				,""													,"車輛CD"				,""	}
				,{"String"		,null	,"Partial"	,ColSearchCarName				,""													,"車輛名"				,""	}
				,{"String"		,null	,"Exact"	,ColSearchDriverCd				,""													,"乗務員CD"				,""	}
				,{"String"		,null	,"Partial"	,ColSearchDriverName			,""													,"乗務員名"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchStatus				,""													,"状況"					,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchTaxFg				,""													,"税区分"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchTaxRate				,""													,"税率"					,""	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchDeliPayMin			,""													,"運賃"					,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchDeliPayMax			,""													,"運賃"					,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchAddDeliPay01Min		,""													,"付帯費用1"			,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchAddDeliPay01Max		,""													,"付帯費用1"			,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchAddDeliPay02Min		,""													,"付帯費用2"			,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchAddDeliPay02Max		,""													,"付帯費用2"			,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchAddDeliPay03Min		,""													,"付帯費用3"			,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchAddDeliPay03Max		,""													,"付帯費用3"			,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchHaighWayPay01Min	,""													,"実費精算分1（内税）"	,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchHaighWayPay01Max	,""													,"実費精算分1（内税）"	,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchHaighWayPay02Min	,""													,"実費精算分2（内税）"	,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchHaighWayPay02Max	,""													,"実費精算分2（内税）"	,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchConsumptionTaxMin	,""													,"消費税"				,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchConsumptionTaxMax	,""													,"消費税"				,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchWithOutTaxTotalMin	,""													,"税別合計金額"			,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchWithOutTaxTotalMax	,""													,"税別合計金額"			,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchTotalPayMin			,""													,"税込請求額合計"		,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchTotalPayMax			,""													,"税込請求額合計"		,"最大"	}
				,{"Integer"		,null	,"Exact"	,ColSearchPayFixFG				,""													,"金額確定フラグ"		,""	}
				,{"Date"		,null	,"RangeStr"	,ColSearchPayFixDateStr		,""													,"金額確定日"			,"開始"	}
				,{"Date"		,null	,"RangeEnd"	,ColSearchPayFixDateEnd		,""													,"金額確定日"			,"終了"	}
				,{"Integer"		,null	,"Exact"	,ColSearchInvoiceStatus		,""													,"支払通知ステータス"	,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchChildrenFG			,""													,"赤黒区分"				,""	}
				,{"String"		,null	,"Exact"	,ColSearchParentHaishaNo		,""													,"親伝票番号"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchMs_DeliWHCD			,B100_DefaultVariable.SearchWhList					,"配達倉庫CD"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchMs_HaishaNo			,""													,"配車番号"				,""	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchMs_BinNoMin			,""													,"便番号"				,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchMs_BinNoMax			,""													,"便番号"				,"最大"	}
				,{"Integer"		,null	,"RangeMin"	,ColSearchMs_MsNoMin			,""													,"明細番号"				,"最小"	}
				,{"Integer"		,null	,"RangeMax"	,ColSearchMs_MsNoMax			,""													,"明細番号"				,"最大"	}
				,{"String"		,null	,"Exact"	,ColSearchMs_InvoiceWHCD		,B100_DefaultVariable.SearchWhList					,"請求倉庫CD"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_InvoiceWHName	,""													,"請求倉庫名"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchMs_cl_cd				,B100_DefaultVariable.SearchClList					,"荷主CD"				,""	}
				,{"String"		,null	,"Exact"	,ColSearchMs_OkuriNo			,""													,"送り状番号"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchNiokuriCd			,""													,"荷送人コード"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchNiokuriDepartmentCd	,""													,"荷送人部署CD"			,""	}
			 	,{"String"		,null	,"Partial"	,ColSearchNiokuriName			,""													,"荷送人名"				,""	}
				,{"String"		,null	,"Prefix"	,ColSearchNiokuriPost			,""													,"荷送人郵便番号"		,""	}
				,{"String"		,null	,"Partial"	,ColSearchNiokuriAdd			,""													,"荷送人住所"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchNioKuriTel			,""													,"荷送人TEL"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchNioKuriFax			,""													,"荷送人FAX"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchNioKuriMail			,""													,"荷送人MAIL"			,""	}
				,{"String"		,null	,"Prefix"	,ColSearchNiokuriMunicCd		,""													,"荷送人市区町村CD"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliCd				,""													,"荷届先コード"			,""	}
				,{"String"		,null	,"Exact"	,ColSearchClDeliCd				,""													,"荷主荷届先コード"		,""	}
				,{"String"		,null	,"Exact"	,ColSearchDeliDepartmentCd	,""													,"部署CD"				,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliName				,""													,"荷届先名"				,""	}
				,{"String"		,null	,"Prefix"	,ColSearchDeliPost				,""													,"荷届先郵便番号"		,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliAdd				,""													,"荷届先住所"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliTel				,""													,"荷届先TEL"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliFax				,""													,"荷届先FAX"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchDeliMail				,""													,"荷届先MAIL"			,""	}
				,{"String"		,null	,"Prefix"	,ColSearchDeliMunicCd			,""													,"荷届先市区町村CD"		,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_Status			,""													,"配達状況"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_FG01				,""													,"フラグ01"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_FG02				,""													,"フラグ02"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_FG03				,""													,"フラグ03"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_FG04				,""													,"フラグ04"				,""	}
				,{"Integer"		,null	,"Exact"	,ColSearchMs_FG05				,""													,"フラグ05"				,""	}
				,{"Integer"		,null	,"Partial"	,ColSearchMs_Com				,""													,"コメント"				,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_Com01				,""													,"コメント01"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_Com02				,""													,"コメント02"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_Com03				,""													,"コメント03"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_Com04				,""													,"コメント04"			,""	}
				,{"String"		,null	,"Partial"	,ColSearchMs_Com05				,""													,"コメント05"			,""	}
				,{"DateTime"	,null	,"RangeStr"	,ColSearchMs_EntryDateStr		,""													,"登録日時"				,"開始"	}
				,{"DateTime"	,null	,"RangeEnd"	,ColSearchMs_EntryDateEnd		,""													,"登録日時"				,"終了"	}
				,{"DateTime"	,null	,"RangeStr"	,ColSearchMs_UpdateDateStr	,""													,"更新日時"				,"開始"	}
				,{"DateTime"	,null	,"RangeEnd"	,ColSearchMs_UpdateDateEnd	,""													,"更新日時"				,"終了"	}
				,{"String"		,null	,"Exact"	,ColSearchMs_EntryUser			,""													,"登録者"				,""	}
				,{"String"		,null	,"Exact"	,ColSearchMs_UpdateUser		,""													,"更新者"				,""	}
			};
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	
	private static Object[][] HaishaMsRt(ArrayList<String> SearchDeliWHCD,
			ArrayList<String> SearchDeliWHName,
			ArrayList<String> SearchHaishaNo,
			ArrayList<String> SearchPlanDateStr,
			ArrayList<String> SearchPlanDateEnd,
			ArrayList<String> SearchShipDateStr,
			ArrayList<String> SearchShipDateEnd,
			ArrayList<String> SearchSPPlanDateStr,
			ArrayList<String> SearchSPPlanDateEnd,
			ArrayList<String> SearchSPDateStr,
			ArrayList<String> SearchSPDateEnd,
			ArrayList<Float> SearchotalWeightMin,
			ArrayList<Float> SearchotalWeightMax,
			ArrayList<Float> SearchTotalSizeMin,
			ArrayList<Float> SearchTotalSizeMax,
			ArrayList<Integer> SearchTotalQtyMin,
			ArrayList<Integer> SearchTotalQtyMax,
			ArrayList<String> SearchDeliveryTypeCd,
			ArrayList<String> SearchDeliTypeName,
			ArrayList<String> SearchDeliveryTypeCd02,
			ArrayList<String> SearchDeliTypeName02,
			ArrayList<String> SearchDeliveryTypeCd03,
			ArrayList<String> SearchDeliTypeName03,
			ArrayList<String> SearchDeliveryTypeCd04,
			ArrayList<String> SearchDeliTypeName04,
			ArrayList<String> SearchDeliveryTypeCd05,
			ArrayList<String> SearchDeliTypeName05,
			ArrayList<String> SearchDeliCompCd,
			ArrayList<String> SearchDeliCompName,
			ArrayList<String> SearchCarCd,
			ArrayList<String> SearchCarName,
			ArrayList<String> SearchDriverCd,
			ArrayList<String> SearchDriverName,
			ArrayList<Integer> SearchStatus,
			ArrayList<Integer> SearchTaxFg,
			ArrayList<Integer> SearchTaxRate,
			ArrayList<Integer> SearchDeliPayMin,
			ArrayList<Integer> SearchDeliPayMax,
			ArrayList<Integer> SearchAddDeliPay01Min,
			ArrayList<Integer> SearchAddDeliPay01Max,
			ArrayList<Integer> SearchAddDeliPay02Min,
			ArrayList<Integer> SearchAddDeliPay02Max,
			ArrayList<Integer> SearchAddDeliPay03Min,
			ArrayList<Integer> SearchAddDeliPay03Max,
			ArrayList<Integer> SearchHaighWayPay01Min,
			ArrayList<Integer> SearchHaighWayPay01Max,
			ArrayList<Integer> SearchHaighWayPay02Min,
			ArrayList<Integer> SearchHaighWayPay02Max,
			ArrayList<Integer> SearchConsumptionTaxMin,
			ArrayList<Integer> SearchConsumptionTaxMax,
			ArrayList<Integer> SearchWithOutTaxTotalMin,
			ArrayList<Integer> SearchWithOutTaxTotalMax,
			ArrayList<Integer> SearchTotalPayMin,
			ArrayList<Integer> SearchTotalPayMax,
			ArrayList<Integer> SearchPayFixFG,
			ArrayList<String> SearchPayFixDateStr,
			ArrayList<String> SearchPayFixDateEnd,
			ArrayList<Integer> SearchInvoiceStatus,
			ArrayList<Integer> SearchChildrenFG,
			ArrayList<String> SearchParentHaishaNo,
			ArrayList<String> SearchMs_DeliWHCD,
			ArrayList<String> SearchMs_HaishaNo,
			ArrayList<Integer> SearchMs_BinNoMin,
			ArrayList<Integer> SearchMs_BinNoMax,
			ArrayList<Integer> SearchMs_MsNoMin,
			ArrayList<Integer> SearchMs_MsNoMax,
			ArrayList<String> SearchMs_InvoiceWHCD,
			ArrayList<String> SearchMs_InvoiceWHName,
			ArrayList<String> SearchMs_cl_cd,
			ArrayList<String> SearchMs_OkuriNo,
			ArrayList<String> SearchNiokuriCd,
			ArrayList<String> SearchNiokuriDepartmentCd,
	 		ArrayList<String> SearchNiokuriName,
			ArrayList<String> SearchNiokuriPost,
			ArrayList<String> SearchNiokuriAdd,
			ArrayList<String> SearchNioKuriTel,
			ArrayList<String> SearchNioKuriFax,
			ArrayList<String> SearchNioKuriMail,
			ArrayList<String> SearchNiokuriMunicCd,
			ArrayList<String> SearchDeliCd,
			ArrayList<String> SearchClDeliCd,
			ArrayList<String> SearchDeliDepartmentCd,
			ArrayList<String> SearchDeliName,
			ArrayList<String> SearchDeliPost,
			ArrayList<String> SearchDeliAdd,
			ArrayList<String> SearchDeliTel,
			ArrayList<String> SearchDeliFax,
			ArrayList<String> SearchDeliMail,
			ArrayList<String> SearchDeliMunicCd,
			ArrayList<Integer> SearchMs_Status,
			ArrayList<Integer> SearchMs_FG01,
			ArrayList<Integer> SearchMs_FG02,
			ArrayList<Integer> SearchMs_FG03,
			ArrayList<Integer> SearchMs_FG04,
			ArrayList<Integer> SearchMs_FG05,
			ArrayList<String> SearchMs_Com,
			ArrayList<String> SearchMs_Com01,
			ArrayList<String> SearchMs_Com02,
			ArrayList<String> SearchMs_Com03,
			ArrayList<String> SearchMs_Com04,
			ArrayList<String> SearchMs_Com05,
			ArrayList<String> SearchMs_EntryDateStr,
			ArrayList<String> SearchMs_EntryDateEnd,
			ArrayList<String> SearchMs_UpdateDateStr,
			ArrayList<String> SearchMs_UpdateDateEnd,
			ArrayList<String> SearchMs_EntryUser,
			ArrayList<String> SearchMs_UpdateUser,
			boolean AllSearch){
		
		Object[][] Definition = T100_OkuriHdRt.DefinitionRt();
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]){
				case ColSearchDeliWHCD:	
					Definition[i][1]	= SearchDeliWHCD;
					break;
				case ColSearchDeliWHName:	
					Definition[i][1]	= SearchDeliWHName;
					break;
				case ColSearchHaishaNo:	
					Definition[i][1]	= SearchHaishaNo;
					break;
				case ColSearchPlanDateStr:	
					Definition[i][1]	= SearchPlanDateStr;
					break;
				case ColSearchPlanDateEnd:	
					Definition[i][1]	= SearchPlanDateStr;
					break;
				case ColSearchShipDateStr:	
					Definition[i][1]	= SearchShipDateStr;
					break;
				case ColSearchShipDateEnd:	
					Definition[i][1]	= SearchShipDateEnd;
					break;
				case ColSearchSPPlanDateStr:	
					Definition[i][1]	= SearchSPPlanDateStr;
					break;
				case ColSearchSPPlanDateEnd:	
					Definition[i][1]	= SearchSPPlanDateEnd;
					break;
				case ColSearchSPDateStr:	
					Definition[i][1]	= SearchSPDateStr;
					break;
				case ColSearchSPDateEnd:	
					Definition[i][1]	= SearchSPDateEnd;
					break;
				case ColSearchotalWeightMin:	
					Definition[i][1]	= SearchotalWeightMin;
					break;
				case ColSearchotalWeightMax:	
					Definition[i][1]	= SearchotalWeightMax;
					break;
				case ColSearchTotalSizeMin:	
					Definition[i][1]	= SearchTotalSizeMin;
					break;
				case ColSearchTotalSizeMax:	
					Definition[i][1]	= SearchTotalSizeMax;
					break;
				case ColSearchTotalQtyMin:	
					Definition[i][1]	= SearchTotalQtyMin;
					break;
				case ColSearchTotalQtyMax:	
					Definition[i][1]	= SearchTotalQtyMax;
					break;
				case ColSearchDeliveryTypeCd:	
					Definition[i][1]	= SearchDeliveryTypeCd;
					break;
				case ColSearchDeliTypeName:	
					Definition[i][1]	= SearchDeliTypeName;
					break;
				case ColSearchDeliveryTypeCd02:	
					Definition[i][1]	= SearchDeliveryTypeCd02;
					break;
				case ColSearchDeliTypeName02:	
					Definition[i][1]	= SearchDeliTypeName02;
					break;
				case ColSearchDeliveryTypeCd03:	
					Definition[i][1]	= SearchDeliveryTypeCd03;
					break;
				case ColSearchDeliTypeName03:	
					Definition[i][1]	= SearchDeliTypeName03;
					break;
				case ColSearchDeliveryTypeCd04:	
					Definition[i][1]	= SearchDeliveryTypeCd04;
					break;
				case ColSearchDeliTypeName04:	
					Definition[i][1]	= SearchDeliTypeName04;
					break;
				case ColSearchDeliveryTypeCd05:	
					Definition[i][1]	= SearchDeliveryTypeCd05;
					break;
				case ColSearchDeliTypeName05:	
					Definition[i][1]	= SearchDeliTypeName05;
					break;
				case ColSearchDeliCompCd:	
					Definition[i][1]	= SearchDeliCompCd;
					break;
				case ColSearchDeliCompName:	
					Definition[i][1]	= SearchDeliCompName;
					break;
				case ColSearchCarCd:	
					Definition[i][1]	= SearchCarCd;
					break;
				case ColSearchCarName:	
					Definition[i][1]	= SearchCarName;
					break;
				case ColSearchDriverCd:	
					Definition[i][1]	= SearchDriverCd;
					break;
				case ColSearchDriverName:	
					Definition[i][1]	= SearchDriverName;
					break;
				case ColSearchStatus:	
					Definition[i][1]	= SearchStatus;
					break;
				case ColSearchTaxFg:	
					Definition[i][1]	= SearchTaxFg;
					break;
				case ColSearchTaxRate:	
					Definition[i][1]	= SearchTaxRate;
					break;
				case ColSearchDeliPayMin:	
					Definition[i][1]	= SearchDeliPayMin;
					break;
				case ColSearchDeliPayMax:	
					Definition[i][1]	= SearchDeliPayMax;
					break;
				case ColSearchAddDeliPay01Min:	
					Definition[i][1]	= SearchAddDeliPay01Min;
					break;
				case ColSearchAddDeliPay01Max:	
					Definition[i][1]	= SearchAddDeliPay01Max;
					break;
				case ColSearchAddDeliPay02Min:	
					Definition[i][1]	= SearchAddDeliPay02Min;
					break;
				case ColSearchAddDeliPay02Max:	
					Definition[i][1]	= SearchAddDeliPay02Max;
					break;
				case ColSearchAddDeliPay03Min:	
					Definition[i][1]	= SearchAddDeliPay03Min;
					break;
				case ColSearchAddDeliPay03Max:	
					Definition[i][1]	= SearchAddDeliPay03Max;
					break;
				case ColSearchHaighWayPay01Min:	
					Definition[i][1]	= SearchHaighWayPay01Min;
					break;
				case ColSearchHaighWayPay01Max:	
					Definition[i][1]	= SearchHaighWayPay01Max;
					break;
				case ColSearchHaighWayPay02Min:	
					Definition[i][1]	= SearchHaighWayPay02Min;
					break;
				case ColSearchHaighWayPay02Max:	
					Definition[i][1]	= SearchHaighWayPay02Max;
					break;
				case ColSearchConsumptionTaxMin:	
					Definition[i][1]	= SearchConsumptionTaxMin;
					break;
				case ColSearchConsumptionTaxMax:	
					Definition[i][1]	= SearchConsumptionTaxMax;
					break;
				case ColSearchWithOutTaxTotalMin:	
					Definition[i][1]	= SearchWithOutTaxTotalMin;
					break;
				case ColSearchWithOutTaxTotalMax:	
					Definition[i][1]	= SearchWithOutTaxTotalMax;
					break;
				case ColSearchTotalPayMin:	
					Definition[i][1]	= SearchTotalPayMin;
					break;
				case ColSearchTotalPayMax:	
					Definition[i][1]	= SearchTotalPayMax;
					break;
				case ColSearchPayFixFG:	
					Definition[i][1]	= SearchPayFixFG;
					break;
				case ColSearchPayFixDateStr:	
					Definition[i][1]	= SearchPayFixDateStr;
					break;
				case ColSearchPayFixDateEnd:	
					Definition[i][1]	= SearchPayFixDateEnd;
					break;
				case ColSearchInvoiceStatus:	
					Definition[i][1]	= SearchInvoiceStatus;
					break;
				case ColSearchChildrenFG:	
					Definition[i][1]	= SearchChildrenFG;
					break;
				case ColSearchParentHaishaNo:	
					Definition[i][1]	= SearchParentHaishaNo;
					break;
				case ColSearchMs_DeliWHCD:	
					Definition[i][1]	= SearchMs_DeliWHCD;
					break;
				case ColSearchMs_HaishaNo:	
					Definition[i][1]	= SearchMs_HaishaNo;
					break;
				case ColSearchMs_BinNoMin:	
					Definition[i][1]	= SearchMs_BinNoMin;
					break;
				case ColSearchMs_BinNoMax:	
					Definition[i][1]	= SearchMs_BinNoMax;
					break;
				case ColSearchMs_MsNoMin:	
					Definition[i][1]	= SearchMs_MsNoMin;
					break;
				case ColSearchMs_MsNoMax:	
					Definition[i][1]	= SearchMs_MsNoMax;
					break;
				case ColSearchMs_InvoiceWHCD:	
					Definition[i][1]	= SearchMs_InvoiceWHCD;
					break;
				case ColSearchMs_InvoiceWHName:	
					Definition[i][1]	= SearchMs_InvoiceWHName;
					break;
				case ColSearchMs_cl_cd:	
					Definition[i][1]	= SearchMs_cl_cd;
					break;
				case ColSearchMs_OkuriNo:	
					Definition[i][1]	= SearchMs_OkuriNo;
					break;
				case ColSearchNiokuriCd:	
					Definition[i][1]	= SearchNiokuriCd;
					break;
				case ColSearchNiokuriDepartmentCd:	
					Definition[i][1]	= SearchNiokuriDepartmentCd;
					break;
				case ColSearchNiokuriName:	
					Definition[i][1]	= SearchNiokuriName;
					break;
				case ColSearchNiokuriPost:	
					Definition[i][1]	= SearchNiokuriPost;
					break;
				case ColSearchNiokuriAdd:	
					Definition[i][1]	= SearchNiokuriAdd;
					break;
				case ColSearchNioKuriTel:	
					Definition[i][1]	= SearchNioKuriTel;
					break;
				case ColSearchNioKuriFax:	
					Definition[i][1]	= SearchNioKuriFax;
					break;
				case ColSearchNioKuriMail:	
					Definition[i][1]	= SearchNioKuriMail;
					break;
				case ColSearchNiokuriMunicCd:	
					Definition[i][1]	= SearchNiokuriMunicCd;
					break;
				case ColSearchDeliCd:	
					Definition[i][1]	= SearchDeliCd;
					break;
				case ColSearchClDeliCd:	
					Definition[i][1]	= SearchClDeliCd;
					break;
				case ColSearchDeliDepartmentCd:	
					Definition[i][1]	= SearchDeliDepartmentCd;
					break;
				case ColSearchDeliName:	
					Definition[i][1]	= SearchDeliName;
					break;
				case ColSearchDeliPost:	
					Definition[i][1]	= SearchDeliPost;
					break;
				case ColSearchDeliAdd:	
					Definition[i][1]	= SearchDeliAdd;
					break;
				case ColSearchDeliTel:	
					Definition[i][1]	= SearchDeliTel;
					break;
				case ColSearchDeliFax:	
					Definition[i][1]	= SearchDeliFax;
					break;
				case ColSearchDeliMail:	
					Definition[i][1]	= SearchDeliMail;
					break;
				case ColSearchDeliMunicCd:	
					Definition[i][1]	= SearchDeliMunicCd;
					break;
				case ColSearchMs_Status:	
					Definition[i][1]	= SearchMs_Status;
					break;
				case ColSearchMs_FG01:	
					Definition[i][1]	= SearchMs_FG01;
					break;
				case ColSearchMs_FG02:	
					Definition[i][1]	= SearchMs_FG02;
					break;
				case ColSearchMs_FG03:	
					Definition[i][1]	= SearchMs_FG03;
					break;
				case ColSearchMs_FG04:	
					Definition[i][1]	= SearchMs_FG04;
					break;
				case ColSearchMs_FG05:	
					Definition[i][1]	= SearchMs_FG05;
					break;
				case ColSearchMs_Com:	
					Definition[i][1]	= SearchMs_Com;
					break;
				case ColSearchMs_Com01:	
					Definition[i][1]	= SearchMs_Com01;
					break;
				case ColSearchMs_Com02:	
					Definition[i][1]	= SearchMs_Com02;
					break;
				case ColSearchMs_Com03:	
					Definition[i][1]	= SearchMs_Com03;
					break;
				case ColSearchMs_Com04:	
					Definition[i][1]	= SearchMs_Com04;
					break;
				case ColSearchMs_Com05:	
					Definition[i][1]	= SearchMs_Com05;
					break;
				case ColSearchMs_EntryDateStr:	
					Definition[i][1]	= SearchMs_EntryDateStr;
					break;
				case ColSearchMs_EntryDateEnd:	
					Definition[i][1]	= SearchMs_EntryDateEnd;
					break;
				case ColSearchMs_UpdateDateStr:	
					Definition[i][1]	= SearchMs_UpdateDateStr;
					break;
				case ColSearchMs_UpdateDateEnd:	
					Definition[i][1]	= SearchMs_UpdateDateEnd;
					break;
				case ColSearchMs_EntryUser:	
					Definition[i][1]	= SearchMs_EntryUser;
					break;
				case ColSearchMs_UpdateUser:	
					Definition[i][1]	= SearchMs_UpdateUser;
					break;
				default:
						break;			
			};
		}
		/*
		日付系検索最小は念のため00:00:00扱い
		日付系検索項目最大は一日進めて00:00:00扱い
		検索条件の重複除去
		*/
		Definition	= B100_ArraySearchControl.SearchDefinitionControl(Definition);
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]){
				case ColSearchDeliWHCD:	
					SearchDeliWHCD = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliWHName:	
					SearchDeliWHName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchHaishaNo:	
					SearchHaishaNo = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchPlanDateStr:	
					SearchPlanDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchPlanDateEnd:	
					SearchPlanDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchShipDateStr:	
					SearchShipDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchShipDateEnd:	
					SearchShipDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchSPPlanDateStr:	
					SearchSPPlanDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchSPPlanDateEnd:	
					SearchSPPlanDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchSPDateStr:	
					SearchSPDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchSPDateEnd:	
					SearchSPDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchotalWeightMin:	
					SearchotalWeightMin = (ArrayList<Float>)Definition[i][1];
					break;
				case ColSearchotalWeightMax:	
					SearchotalWeightMax = (ArrayList<Float>)Definition[i][1];
					break;
				case ColSearchTotalSizeMin:	
					SearchTotalSizeMin = (ArrayList<Float>)Definition[i][1];
					break;
				case ColSearchTotalSizeMax:	
					SearchTotalSizeMax = (ArrayList<Float>)Definition[i][1];
					break;
				case ColSearchTotalQtyMin:	
					SearchTotalQtyMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchTotalQtyMax:	
					SearchTotalQtyMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchDeliveryTypeCd:	
					SearchDeliveryTypeCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTypeName:	
					SearchDeliTypeName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliveryTypeCd02:	
					SearchDeliveryTypeCd02 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTypeName02:	
					SearchDeliTypeName02 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliveryTypeCd03:	
					SearchDeliveryTypeCd03 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTypeName03:	
					SearchDeliTypeName03 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliveryTypeCd04:	
					SearchDeliveryTypeCd04 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTypeName04:	
					SearchDeliTypeName04 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliveryTypeCd05:	
					SearchDeliveryTypeCd05 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTypeName05:	
					SearchDeliTypeName05 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliCompCd:	
					SearchDeliCompCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliCompName:	
					SearchDeliCompName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchCarCd:	
					SearchCarCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchCarName:	
					SearchCarName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverCd:	
					SearchDriverCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverName:	
					SearchDriverName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchStatus:	
					SearchStatus = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchTaxFg:	
					SearchTaxFg = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchTaxRate:	
					SearchTaxRate = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchDeliPayMin:	
					SearchDeliPayMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchDeliPayMax:	
					SearchDeliPayMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay01Min:	
					SearchAddDeliPay01Min = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay01Max:	
					SearchAddDeliPay01Max = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay02Min:	
					SearchAddDeliPay02Min = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay02Max:	
					SearchAddDeliPay02Max = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay03Min:	
					SearchAddDeliPay03Min = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchAddDeliPay03Max:	
					SearchAddDeliPay03Max = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchHaighWayPay01Min:	
					SearchHaighWayPay01Min = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchHaighWayPay01Max:	
					SearchHaighWayPay01Max = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchHaighWayPay02Min:	
					SearchHaighWayPay02Min = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchHaighWayPay02Max:	
					SearchHaighWayPay02Max = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchConsumptionTaxMin:	
					SearchConsumptionTaxMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchConsumptionTaxMax:	
					SearchConsumptionTaxMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchWithOutTaxTotalMin:	
					SearchWithOutTaxTotalMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchWithOutTaxTotalMax:	
					SearchWithOutTaxTotalMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchTotalPayMin:	
					SearchTotalPayMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchTotalPayMax:	
					SearchTotalPayMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchPayFixFG:	
					SearchPayFixFG = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchPayFixDateStr:	
					SearchPayFixDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchPayFixDateEnd:	
					SearchPayFixDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchInvoiceStatus:	
					SearchInvoiceStatus = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchChildrenFG:	
					SearchChildrenFG = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchParentHaishaNo:	
					SearchParentHaishaNo = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_DeliWHCD:	
					SearchMs_DeliWHCD = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_HaishaNo:	
					SearchMs_HaishaNo = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_BinNoMin:	
					SearchMs_BinNoMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_BinNoMax:	
					SearchMs_BinNoMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_MsNoMin:	
					SearchMs_MsNoMin = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_MsNoMax:	
					SearchMs_MsNoMax = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_InvoiceWHCD:	
					SearchMs_InvoiceWHCD = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_InvoiceWHName:	
					SearchMs_InvoiceWHName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_cl_cd:	
					SearchMs_cl_cd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_OkuriNo:	
					SearchMs_OkuriNo = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriCd:	
					SearchNiokuriCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriDepartmentCd:	
					SearchNiokuriDepartmentCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriName:	
					SearchNiokuriName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriPost:	
					SearchNiokuriPost = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriAdd:	
					SearchNiokuriAdd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNioKuriTel:	
					SearchNioKuriTel = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNioKuriFax:	
					SearchNioKuriFax = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNioKuriMail:	
					SearchNioKuriMail = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchNiokuriMunicCd:	
					SearchNiokuriMunicCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliCd:	
					SearchDeliCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchClDeliCd:	
					SearchClDeliCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliDepartmentCd:	
					SearchDeliDepartmentCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliName:	
					SearchDeliName = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliPost:	
					SearchDeliPost = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliAdd:	
					SearchDeliAdd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliTel:	
					SearchDeliTel = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliFax:	
					SearchDeliFax = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliMail:	
					SearchDeliMail = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDeliMunicCd:	
					SearchDeliMunicCd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Status:	
					SearchMs_Status = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_FG01:	
					SearchMs_FG01 = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_FG02:	
					SearchMs_FG02 = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_FG03:	
					SearchMs_FG03 = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_FG04:	
					SearchMs_FG04 = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_FG05:	
					SearchMs_FG05 = (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchMs_Com:	
					SearchMs_Com = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Com01:	
					SearchMs_Com01 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Com02:	
					SearchMs_Com02 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Com03:	
					SearchMs_Com03 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Com04:	
					SearchMs_Com04 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_Com05:	
					SearchMs_Com05 = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_EntryDateStr:	
					SearchMs_EntryDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_EntryDateEnd:	
					SearchMs_EntryDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_UpdateDateStr:	
					SearchMs_UpdateDateStr = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_UpdateDateEnd:	
					SearchMs_UpdateDateEnd = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_EntryUser:	
					SearchMs_EntryUser = (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMs_UpdateUser:	
					SearchMs_UpdateUser = (ArrayList<String>)Definition[i][1];
					break;
				default:
						break;
			};
		}
		
		Object[][] Rt = HaishaMsRtMain(SearchDeliWHCD,
				SearchDeliWHName,
				SearchHaishaNo,
				SearchPlanDateStr,
				SearchPlanDateEnd,
				SearchShipDateStr,
				SearchShipDateEnd,
				SearchSPPlanDateStr,
				SearchSPPlanDateEnd,
				SearchSPDateStr,
				SearchSPDateEnd,
				SearchotalWeightMin,
				SearchotalWeightMax,
				SearchTotalSizeMin,
				SearchTotalSizeMax,
				SearchTotalQtyMin,
				SearchTotalQtyMax,
				SearchDeliveryTypeCd,
				SearchDeliTypeName,
				SearchDeliveryTypeCd02,
				SearchDeliTypeName02,
				SearchDeliveryTypeCd03,
				SearchDeliTypeName03,
				SearchDeliveryTypeCd04,
				SearchDeliTypeName04,
				SearchDeliveryTypeCd05,
				SearchDeliTypeName05,
				SearchDeliCompCd,
				SearchDeliCompName,
				SearchCarCd,
				SearchCarName,
				SearchDriverCd,
				SearchDriverName,
				SearchStatus,
				SearchTaxFg,
				SearchTaxRate,
				SearchDeliPayMin,
				SearchDeliPayMax,
				SearchAddDeliPay01Min,
				SearchAddDeliPay01Max,
				SearchAddDeliPay02Min,
				SearchAddDeliPay02Max,
				SearchAddDeliPay03Min,
				SearchAddDeliPay03Max,
				SearchHaighWayPay01Min,
				SearchHaighWayPay01Max,
				SearchHaighWayPay02Min,
				SearchHaighWayPay02Max,
				SearchConsumptionTaxMin,
				SearchConsumptionTaxMax,
				SearchWithOutTaxTotalMin,
				SearchWithOutTaxTotalMax,
				SearchTotalPayMin,
				SearchTotalPayMax,
				SearchPayFixFG,
				SearchPayFixDateStr,
				SearchPayFixDateEnd,
				SearchInvoiceStatus,
				SearchChildrenFG,
				SearchParentHaishaNo,
				SearchMs_DeliWHCD,
				SearchMs_HaishaNo,
				SearchMs_BinNoMin,
				SearchMs_BinNoMax,
				SearchMs_MsNoMin,
				SearchMs_MsNoMax,
				SearchMs_InvoiceWHCD,
				SearchMs_InvoiceWHName,
				SearchMs_cl_cd,
				SearchMs_OkuriNo,
				SearchNiokuriCd,
				SearchNiokuriDepartmentCd,
		 		SearchNiokuriName,
				SearchNiokuriPost,
				SearchNiokuriAdd,
				SearchNioKuriTel,
				SearchNioKuriFax,
				SearchNioKuriMail,
				SearchNiokuriMunicCd,
				SearchDeliCd,
				SearchClDeliCd,
				SearchDeliDepartmentCd,
				SearchDeliName,
				SearchDeliPost,
				SearchDeliAdd,
				SearchDeliTel,
				SearchDeliFax,
				SearchDeliMail,
				SearchDeliMunicCd,
				SearchMs_Status,
				SearchMs_FG01,
				SearchMs_FG02,
				SearchMs_FG03,
				SearchMs_FG04,
				SearchMs_FG05,
				SearchMs_Com,
				SearchMs_Com01,
				SearchMs_Com02,
				SearchMs_Com03,
				SearchMs_Com04,
				SearchMs_Com05,
				SearchMs_EntryDateStr,
				SearchMs_EntryDateEnd,
				SearchMs_UpdateDateStr,
				SearchMs_UpdateDateEnd,
				SearchMs_EntryUser,
				SearchMs_UpdateUser,
				AllSearch);
		return Rt;
	}
	
	private static Object[][] HaishaMsRtMain(
			ArrayList<String> SearchDeliWHCD,
			ArrayList<String> SearchDeliWHName,
			ArrayList<String> SearchHaishaNo,
			ArrayList<String> SearchPlanDateStr,
			ArrayList<String> SearchPlanDateEnd,
			ArrayList<String> SearchShipDateStr,
			ArrayList<String> SearchShipDateEnd,
			ArrayList<String> SearchSPPlanDateStr,
			ArrayList<String> SearchSPPlanDateEnd,
			ArrayList<String> SearchSPDateStr,
			ArrayList<String> SearchSPDateEnd,
			ArrayList<Float> SearchotalWeightMin,
			ArrayList<Float> SearchotalWeightMax,
			ArrayList<Float> SearchTotalSizeMin,
			ArrayList<Float> SearchTotalSizeMax,
			ArrayList<Integer> SearchTotalQtyMin,
			ArrayList<Integer> SearchTotalQtyMax,
			ArrayList<String> SearchDeliveryTypeCd,
			ArrayList<String> SearchDeliTypeName,
			ArrayList<String> SearchDeliveryTypeCd02,
			ArrayList<String> SearchDeliTypeName02,
			ArrayList<String> SearchDeliveryTypeCd03,
			ArrayList<String> SearchDeliTypeName03,
			ArrayList<String> SearchDeliveryTypeCd04,
			ArrayList<String> SearchDeliTypeName04,
			ArrayList<String> SearchDeliveryTypeCd05,
			ArrayList<String> SearchDeliTypeName05,
			ArrayList<String> SearchDeliCompCd,
			ArrayList<String> SearchDeliCompName,
			ArrayList<String> SearchCarCd,
			ArrayList<String> SearchCarName,
			ArrayList<String> SearchDriverCd,
			ArrayList<String> SearchDriverName,
			ArrayList<Integer> SearchStatus,
			ArrayList<Integer> SearchTaxFg,
			ArrayList<Integer> SearchTaxRate,
			ArrayList<Integer> SearchDeliPayMin,
			ArrayList<Integer> SearchDeliPayMax,
			ArrayList<Integer> SearchAddDeliPay01Min,
			ArrayList<Integer> SearchAddDeliPay01Max,
			ArrayList<Integer> SearchAddDeliPay02Min,
			ArrayList<Integer> SearchAddDeliPay02Max,
			ArrayList<Integer> SearchAddDeliPay03Min,
			ArrayList<Integer> SearchAddDeliPay03Max,
			ArrayList<Integer> SearchHaighWayPay01Min,
			ArrayList<Integer> SearchHaighWayPay01Max,
			ArrayList<Integer> SearchHaighWayPay02Min,
			ArrayList<Integer> SearchHaighWayPay02Max,
			ArrayList<Integer> SearchConsumptionTaxMin,
			ArrayList<Integer> SearchConsumptionTaxMax,
			ArrayList<Integer> SearchWithOutTaxTotalMin,
			ArrayList<Integer> SearchWithOutTaxTotalMax,
			ArrayList<Integer> SearchTotalPayMin,
			ArrayList<Integer> SearchTotalPayMax,
			ArrayList<Integer> SearchPayFixFG,
			ArrayList<String> SearchPayFixDateStr,
			ArrayList<String> SearchPayFixDateEnd,
			ArrayList<Integer> SearchInvoiceStatus,
			ArrayList<Integer> SearchChildrenFG,
			ArrayList<String> SearchParentHaishaNo,
			ArrayList<String> SearchMs_DeliWHCD,
			ArrayList<String> SearchMs_HaishaNo,
			ArrayList<Integer> SearchMs_BinNoMin,
			ArrayList<Integer> SearchMs_BinNoMax,
			ArrayList<Integer> SearchMs_MsNoMin,
			ArrayList<Integer> SearchMs_MsNoMax,
			ArrayList<String> SearchMs_InvoiceWHCD,
			ArrayList<String> SearchMs_InvoiceWHName,
			ArrayList<String> SearchMs_cl_cd,
			ArrayList<String> SearchMs_OkuriNo,
			ArrayList<String> SearchNiokuriCd,
			ArrayList<String> SearchNiokuriDepartmentCd,
	 		ArrayList<String> SearchNiokuriName,
			ArrayList<String> SearchNiokuriPost,
			ArrayList<String> SearchNiokuriAdd,
			ArrayList<String> SearchNioKuriTel,
			ArrayList<String> SearchNioKuriFax,
			ArrayList<String> SearchNioKuriMail,
			ArrayList<String> SearchNiokuriMunicCd,
			ArrayList<String> SearchDeliCd,
			ArrayList<String> SearchClDeliCd,
			ArrayList<String> SearchDeliDepartmentCd,
			ArrayList<String> SearchDeliName,
			ArrayList<String> SearchDeliPost,
			ArrayList<String> SearchDeliAdd,
			ArrayList<String> SearchDeliTel,
			ArrayList<String> SearchDeliFax,
			ArrayList<String> SearchDeliMail,
			ArrayList<String> SearchDeliMunicCd,
			ArrayList<Integer> SearchMs_Status,
			ArrayList<Integer> SearchMs_FG01,
			ArrayList<Integer> SearchMs_FG02,
			ArrayList<Integer> SearchMs_FG03,
			ArrayList<Integer> SearchMs_FG04,
			ArrayList<Integer> SearchMs_FG05,
			ArrayList<String> SearchMs_Com,
			ArrayList<String> SearchMs_Com01,
			ArrayList<String> SearchMs_Com02,
			ArrayList<String> SearchMs_Com03,
			ArrayList<String> SearchMs_Com04,
			ArrayList<String> SearchMs_Com05,
			ArrayList<String> SearchMs_EntryDateStr,
			ArrayList<String> SearchMs_EntryDateEnd,
			ArrayList<String> SearchMs_UpdateDateStr,
			ArrayList<String> SearchMs_UpdateDateEnd,
			ArrayList<String> SearchMs_EntryUser,
			ArrayList<String> SearchMs_UpdateUser,
			boolean AllSearch){
		Object[][] Rt = new Object[0][RtHaishaMsRt().length];
		
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		
		String sql = "select "
				//ヘッダ由来
				+" KT020_HAISHA_HD.DeliWHCD) 			as DeliWHCD ,\n"			//配達倉庫CD
				+"(DWH.WHName)							as DeliWHName ,\n"			//配達倉庫名
				+"(KT020_HAISHA_HD.HaishaNo) 			as HaishaNo ,\n"			//配車番号
				+"(KT020_HAISHA_HD.PlanDate) 			as PlanDate ,\n"			//出荷予定日
				+"(KT020_HAISHA_HD.ShipDate) 			as ShipDate ,\n"			//出荷実績日
				+"(KT020_HAISHA_HD.SPPlanDate) 			as SPPlanDate ,\n"			//着日指定
				+"(KT020_HAISHA_HD.SPDate) 				as SPDate ,\n"				//着日実績
				+"(KT020_HAISHA_HD.TotalWeight) 		as TotalWeight ,\n"			//荷物重量
				+"(KT020_HAISHA_HD.TotalSize) 			as TotalSize ,\n"			//荷物サイズ
				+"(KT020_HAISHA_HD.TotalQty) 			as TotalQty ,\n"			//個口数
				+"(KT020_HAISHA_HD.DeliveryTypeCd) 		as DeliveryTypeCd ,\n"		//運送タイプ01
				+"(KT020_HAISHA_HD.DeliTypeName) 		as DeliTypeName ,\n"		//運送タイプ名01
				+"(KT020_HAISHA_HD.DeliveryTypeCd02) 	as DeliveryTypeCd02 ,\n"	//運送タイプ02
				+"(KT020_HAISHA_HD.DeliTypeName02) 		as DeliTypeName02 ,\n"		//運送タイプ名02
				+"(KT020_HAISHA_HD.DeliveryTypeCd03) 	as DeliveryTypeCd03 ,\n"	//運送タイプ03
				+"(KT020_HAISHA_HD.DeliTypeName03) 		as DeliTypeName03 ,\n"		//運送タイプ名03
				+"(KT020_HAISHA_HD.DeliveryTypeCd04) 	as DeliveryTypeCd04 ,\n"	//運送タイプ04
				+"(KT020_HAISHA_HD.DeliTypeName04) 		as DeliTypeName04 ,\n"		//運送タイプ名04
				+"(KT020_HAISHA_HD.DeliveryTypeCd05) 	as DeliveryTypeCd05 ,\n"	//運送タイプ05
				+"(KT020_HAISHA_HD.DeliTypeName05) 		as DeliTypeName05 ,\n"		//運送タイプ名05
				+"(KT020_HAISHA_HD.DeliCompCd) 			as DeliCompCd ,\n"			//配送_会社CD
				+"(KT020_HAISHA_HD.DeliCompName) 		as DeliCompName ,\n"		//配送_会社名
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01) as ShippingCompanyName01,\n"	//運送会社表記名
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName02) as ShippingCompanyName02,\n"	//運送会社正式名
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName03) as ShippingCompanyName03,\n"	//運送会社略名
				+"(KT020_HAISHA_HD.CarCd) 				as CarCd ,\n"				//車輛CD
				+"(KT020_HAISHA_HD.CarName) 			as CarName ,\n"				//車輛名
				+"(KM0071_CARMST.CarName01) as CarName01,\n"		//車輛表記名
				+"(KM0071_CARMST.CarName02) as CarName02,\n"		//車輛正式名
				+"(KM0071_CARMST.CarName03) as CarName03,\n"		//車輛略名
				+"(KT020_HAISHA_HD.DriverCd) 			as DriverCd ,\n"			//乗務員CD
				+"(KT020_HAISHA_HD.DriverName) 			as DriverName ,\n"			//乗務員名
				+"(KM0020_USERMST.UserName01) as UserName01,\n"		//乗務員名1
				+"(KM0020_USERMST.UserName02) as UserName02,\n"		//乗務員名2
				+"(KM0020_USERMST.UserName03) as UserName03,\n"		//乗務員名3
				
				+"(KT020_HAISHA_HD.Status) 				as Status ,\n"				//状況
				+"(KT020_HAISHA_HD.TaxFg) 				as TaxFg ,\n"				//税区分
				+"(KT020_HAISHA_HD.TaxRate) 			as TaxRate ,\n"				//税率
				+"(KT020_HAISHA_HD.DeliPay) 			as DeliPay ,\n"				//運賃
				+"(KT020_HAISHA_HD.AddDeliPay01) 		as AddDeliPay01 ,\n"		//付帯費用1
				+"(KT020_HAISHA_HD.AddDeliPay02) 		as AddDeliPay02 ,\n"		//付帯費用2
				+"(KT020_HAISHA_HD.AddDeliPay03) 		as AddDeliPay03 ,\n"		//付帯費用3
				+"(KT020_HAISHA_HD.HaighWayPay01) 		as HaighWayPay01 ,\n"		//実費精算分1（内税）
				+"(KT020_HAISHA_HD.HaighWayPay02) 		as HaighWayPay02 ,\n"		//実費精算分2（内税）
				+"(KT020_HAISHA_HD.ConsumptionTax) 		as ConsumptionTax ,\n"		//消費税
				+"(KT020_HAISHA_HD.WithOutTaxTotal) 	as WithOutTaxTotal ,\n"		//税別合計金額
				+"(KT020_HAISHA_HD.TotalPay) 			as TotalPay ,\n"			//税込請求額合計
				+"(KT020_HAISHA_HD.PayFixFG) 			as PayFixFG ,\n"			//金額確定フラグ
				+"(KT020_HAISHA_HD.PayFixDate) 			as PayFixDate,\n"			//金額確定日時
				+"(KT020_HAISHA_HD.InvoiceStatus) 		as InvoiceStatus ,\n"		//支払通知ステータス
				+"(KT020_HAISHA_HD.ChildrenFG) 			as ChildrenFG ,\n"			//赤黒区分
				+"(KT020_HAISHA_HD.ParentHaishaNo) 		as ParentHaishaNo ,\n"		//親伝票番号
				
				//明細由来
				+"(KT021_HAISHA_MS.DeliWHCD) 			as Ms_DeliWHCD ,\n"			//配達倉庫CD
				+"(KT021_HAISHA_MS.HaishaNo) 			as Ms_HaishaNo ,\n"			//配車番号
				+"(KT021_HAISHA_MS.BinNo) 				as Ms_BinNo ,\n"			//便番号
				+"(KT021_HAISHA_MS.MsNo) 				as Ms_MsNo ,\n"				//明細番号
				+"(KT021_HAISHA_MS.InvoiceWHCD) 		as Ms_InvoiceWHCD ,\n"		//請求倉庫CD
				+"(IWH.WHName)							as DeliWHName ,\n"			//請求倉庫名
				+"(KT021_HAISHA_MS.cl_cd) 				as Ms_cl_cd ,\n"			//荷主CD
				+"(KT021_HAISHA_MS.OkuriNo) 			as Ms_OkuriNo ,\n"			//送り状番号
				
				+"(KT0010_OKURI_HD.NiokuriCd) 			as NiokuriCd,\n"			//荷送人コード
				+"(KT0010_OKURI_HD.NiokuriDepartmentCd)	as NiokuriDepartmentCd,\n"	//荷送人部署CD
 				+"(KT0010_OKURI_HD.NiokuriName01) 		as NiokuriName01,\n"		//荷送人名01
				+"(KT0010_OKURI_HD.NiokuriName02) 		as NiokuriName02,\n"		//荷送人名02
				+"(KT0010_OKURI_HD.NiokuriName03) 		as NiokuriName03,\n"		//荷送人名03
				+"(KT0010_OKURI_HD.NiokuriPost) 		as NiokuriPost,\n"			//荷送人郵便番号
				+"(KT0010_OKURI_HD.NiokuriAdd01) 		as NiokuriAdd01,\n"			//荷送人住所01
				+"(KT0010_OKURI_HD.NiokuriAdd02) 		as NiokuriAdd02,\n"			//荷送人住所02
				+"(KT0010_OKURI_HD.NiokuriAdd03) 		as NiokuriAdd03,\n"			//荷送人住所03
				+"(KT0010_OKURI_HD.NioKuriTel) 			as NioKuriTel,\n"			//荷送人TEL
				+"(KT0010_OKURI_HD.NioKuriFax) 			as NioKuriFax,\n"			//荷送人FAX
				+"(KT0010_OKURI_HD.NioKuriMail) 		as NioKuriMail,\n"			//荷送人MAIL
				+"(KT0010_OKURI_HD.NiokuriMunicCd) 		as NiokuriMunicCd,\n"		//荷送人市区町村CD
				+"(KT0010_OKURI_HD.DeliCd) 				as DeliCd,\n"				//荷届先コード
				+"(KT0010_OKURI_HD.ClDeliCd) 			as ClDeliCd,\n"				//荷主荷届先コード
				+"(KT0010_OKURI_HD.DeliDepartmentCd) 	as DeliDepartmentCd,\n"		//部署CD
				+"(KT0010_OKURI_HD.DeliName01) 			as DeliName01,\n"			//荷届先名01
				+"(KT0010_OKURI_HD.DeliName02) 			as DeliName02,\n"			//荷届先名02
				+"(KT0010_OKURI_HD.DeliName03) 			as DeliName03,\n"			//荷届先名03
				+"(KT0010_OKURI_HD.DeliPost) 			as DeliPost,\n"				//荷届先郵便番号
				+"(KT0010_OKURI_HD.DeliAdd01) 			as DeliAdd01,\n"			//荷届先住所01
				+"(KT0010_OKURI_HD.DeliAdd02) 			as DeliAdd02,\n"			//荷届先住所02
				+"(KT0010_OKURI_HD.DeliAdd03) 			as DeliAdd03,\n"			//荷届先住所03
				+"(KT0010_OKURI_HD.DeliTel) 			as DeliTel,\n"				//荷届先TEL
				+"(KT0010_OKURI_HD.DeliFax) 			as DeliFax,\n"				//荷届先FAX
				+"(KT0010_OKURI_HD.DeliMail) 			as DeliMail,\n"				//荷届先MAIL
				+"(KT0010_OKURI_HD.DeliMunicCd) 		as DeliMunicCd,\n"			//荷届先市区町村CD
				
				+"(KT021_HAISHA_MS.Status) 				as Ms_Status ,\n"			//配達状況
				+"(KT021_HAISHA_MS.FG01) 				as Ms_FG01 ,\n"				//フラグ01
				+"(KT021_HAISHA_MS.FG02) 				as Ms_FG02 ,\n"				//フラグ02
				+"(KT021_HAISHA_MS.FG03) 				as Ms_FG03 ,\n"				//フラグ03
				+"(KT021_HAISHA_MS.FG04) 				as Ms_FG04 ,\n"				//フラグ04
				+"(KT021_HAISHA_MS.FG05) 				as Ms_FG05 ,\n"				//フラグ05
				+"(KT021_HAISHA_MS.Com01) 				as Ms_Com01 ,\n"			//コメント01
				+"(KT021_HAISHA_MS.Com02) 				as Ms_Com02 ,\n"			//コメント02
				+"(KT021_HAISHA_MS.Com03) 				as Ms_Com03 ,\n"			//コメント03
				+"(KT021_HAISHA_MS.Com04) 				as Ms_Com04 ,\n"			//コメント04
				+"(KT021_HAISHA_MS.Com05) 				as Ms_Com05 ,\n"			//コメント05
				+"(KT021_HAISHA_MS.EntryDate) 			as Ms_EntryDate ,\n"		//登録日時
				+"(KT021_HAISHA_MS.UpdateDate) 			as Ms_UpdateDate ,\n"		//更新日時
				+"(KT021_HAISHA_MS.EntryUser) 			as Ms_EntryUser ,\n"		//登録者
				+"(KT021_HAISHA_MS.UpdateUser) 			as Ms_UpdateUser  \n"		//更新者
				
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT021_HAISHA_MS \n"
				
				//配車明細に配車ヘッダ　left outer Join
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT020_HAISHA_HD \n"
				+ " on(KT021_HAISHA_MS.DeliWHCD = KT020_HAISHA_HD.DeliWHCD"
				+ " and KT021_HAISHA_MS.HaishaNo = KT020_HAISHA_HD.HaishaNo"
				+ " )\n"
				
				//配車ヘッダとleft outer Join
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as DWH \n"
				+ " on(KT020_HAISHA_HD.DeliWHCD = "+"DWH.WHCD)\n"
				+" left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST \n"
				+" on(T020_HAISHA_HD.DeliCompCd = KM0070_SHIPPINGCOMPANYMST.ShippingCompanyCd"
				+" )\n"
				
				+" left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0071_CARMST\n"
				+" on( KT020_HAISHA_HD.DeliWHCD   = KM0071_CARMST.WHCD"
				+" and KT020_HAISHA_HD.DeliCompCd = KM0071_CARMST.ShippingCompanyCd"
				+" and KT020_HAISHA_HD.CarCd      = KM0071_CARMST.CarCd"
				+")"
				
				+" left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST\n"
				+" on( KT020_HAISHA_HD.DeliWHCD   = KM0020_USERMST.WHCD"
				+" and KT020_HAISHA_HD.DeliCompCd = KM0020_USERMST.ShippingCompanyCd"
				+" and KT020_HAISHA_HD.DriverCd   = KM0020_USERMST.UserCd"
				+")\n"
				
				//配車明細とleft outer Join
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as IWH"
				+ " on(KT021_HAISHA_MS.InvoiceWHCD = "+"IWH.WHCD)\n"
				
				+" left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT0010_OKURI_HD \n"
				+" on( KT021_HAISHA_MS.cl_cd) = KT0010_OKURI_HD.cl_cd"
				+" and KT021_HAISHA_MS.InvoiceWHCD = KT0010_OKURI_HD.InvoiceWHCD"
				+" and KT021_HAISHA_MS.OkuriNo = KT0010_OKURI_HD.OkuriNo"
				+")\n"
				
				+ " where 1=1 \n";
		
		if(null!=SearchDeliWHCD && 0<SearchDeliWHCD.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliWHCD.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliWHCD = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliWHName && 0<SearchDeliWHName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliWHName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " DWH.WHName like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchHaishaNo && 0<SearchHaishaNo.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchHaishaNo.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.HaishaNo = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchPlanDateStr && 0<SearchPlanDateStr.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchPlanDateStr.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.PlanDate >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchPlanDateEnd && 0<SearchPlanDateEnd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchPlanDateEnd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.PlanDate < ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchShipDateStr && 0<SearchShipDateStr.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchShipDateStr.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ShipDate >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchShipDateEnd && 0<SearchShipDateEnd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchShipDateEnd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ShipDate < ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchSPPlanDateStr && 0<SearchSPPlanDateStr.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchSPPlanDateStr.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.SPPlanDate >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchSPPlanDateEnd && 0<SearchSPPlanDateEnd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchSPPlanDateEnd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.SPPlanDate < ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchSPDateStr && 0<SearchSPDateStr.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchSPDateStr.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.SPDate >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchSPDateEnd && 0<SearchSPDateEnd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchSPDateEnd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.SPDate < ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchotalWeightMin && 0<SearchotalWeightMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchotalWeightMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalWeight >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchotalWeightMax && 0<SearchotalWeightMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchotalWeightMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalWeight <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalSizeMin && 0<SearchTotalSizeMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalSizeMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalSize >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalSizeMax && 0<SearchTotalSizeMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalSizeMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalSize <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalQtyMin && 0<SearchTotalQtyMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalQtyMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalQty) >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalQtyMax && 0<SearchTotalQtyMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalQtyMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalQty) <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliveryTypeCd && 0<SearchDeliveryTypeCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliveryTypeCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliveryTypeCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTypeName && 0<SearchDeliTypeName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTypeName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliTypeName like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliveryTypeCd02 && 0<SearchDeliveryTypeCd02.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliveryTypeCd02.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliveryTypeCd02 = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTypeName02 && 0<SearchDeliTypeName02.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTypeName02.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliTypeName02 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliveryTypeCd03 && 0<SearchDeliveryTypeCd03.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliveryTypeCd03.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliveryTypeCd03 = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTypeName03 && 0<SearchDeliTypeName03.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTypeName03.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliTypeName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliveryTypeCd04 && 0<SearchDeliveryTypeCd04.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliveryTypeCd04.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliveryTypeCd04 = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTypeName04 && 0<SearchDeliTypeName04.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTypeName04.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliTypeName04 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliveryTypeCd05 && 0<SearchDeliveryTypeCd05.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliveryTypeCd05.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliveryTypeCd05 = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTypeName05 && 0<SearchDeliTypeName05.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTypeName05.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliTypeName05 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliCompCd && 0<SearchDeliCompCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliCompCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliCompCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliCompName && 0<SearchDeliCompName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliCompName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliCompName like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName02 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchCarCd && 0<SearchCarCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchCarCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.CarCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchCarName && 0<SearchCarName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchCarName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.CarName like ?";
				sql = sql + " or KM0071_CARMST.CarName01 like ?";
				sql = sql + " or KM0071_CARMST.CarName02 like ?";
				sql = sql + " or KM0071_CARMST.CarName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDriverCd && 0<SearchDriverCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDriverCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DriverCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDriverName && 0<SearchDriverName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDriverName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DriverName like ?";
				sql = sql + " or KM0020_USERMST.UserName01 like ?";
				sql = sql + " or KM0020_USERMST.UserName02 like ?";
				sql = sql + " or KM0020_USERMST.UserName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchStatus && 0<SearchStatus.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchStatus.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.Status = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTaxFg && 0<SearchTaxFg.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTaxFg.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TaxFg = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTaxRate && 0<SearchTaxRate.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTaxRate.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TaxRate = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliPayMin && 0<SearchDeliPayMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliPayMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliPay >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliPayMax && 0<SearchDeliPayMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliPayMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.DeliPay <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay01Min && 0<SearchAddDeliPay01Min.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay01Min.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay01 >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay01Max && 0<SearchAddDeliPay01Max.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay01Max.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay01 <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay02Min && 0<SearchAddDeliPay02Min.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay02Min.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay02 >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay02Max && 0<SearchAddDeliPay02Max.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay02Max.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay02 <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay03Min && 0<SearchAddDeliPay03Min.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay03Min.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay03 >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchAddDeliPay03Max && 0<SearchAddDeliPay03Max.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchAddDeliPay03Max.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.AddDeliPay03 <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchHaighWayPay01Min && 0<SearchHaighWayPay01Min.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchHaighWayPay01Min.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.HaighWayPay01 >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchHaighWayPay01Max && 0<SearchHaighWayPay01Max.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchHaighWayPay01Max.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.HaighWayPay01 <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchHaighWayPay02Min && 0<SearchHaighWayPay02Min.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchHaighWayPay02Min.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.HaighWayPay02 >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchHaighWayPay02Max && 0<SearchHaighWayPay02Max.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchHaighWayPay02Max.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.HaighWayPay02 <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchConsumptionTaxMin && 0<SearchConsumptionTaxMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchConsumptionTaxMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ConsumptionTax >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchConsumptionTaxMax && 0<SearchConsumptionTaxMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchConsumptionTaxMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ConsumptionTax <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchWithOutTaxTotalMin && 0<SearchWithOutTaxTotalMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchWithOutTaxTotalMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.WithOutTaxTotal >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchWithOutTaxTotalMax && 0<SearchWithOutTaxTotalMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchWithOutTaxTotalMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.WithOutTaxTotal <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalPayMin && 0<SearchTotalPayMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalPayMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalPay >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchTotalPayMax && 0<SearchTotalPayMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchTotalPayMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.TotalPay <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchPayFixFG && 0<SearchPayFixFG.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchPayFixFG.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.PayFixFG = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchPayFixDateStr && 0<SearchPayFixDateStr.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchPayFixDateStr.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.PayFixDate >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchPayFixDateEnd && 0<SearchPayFixDateEnd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchPayFixDateEnd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.PayFixDate < ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchInvoiceStatus && 0<SearchInvoiceStatus.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchInvoiceStatus.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.InvoiceStatus = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchChildrenFG && 0<SearchChildrenFG.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchChildrenFG.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ChildrenFG = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchParentHaishaNo && 0<SearchParentHaishaNo.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchParentHaishaNo.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT020_HAISHA_HD.ParentHaishaNo = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_DeliWHCD && 0<SearchMs_DeliWHCD.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_DeliWHCD.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.DeliWHCD = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_HaishaNo && 0<SearchMs_HaishaNo.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_HaishaNo.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.HaishaNo = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_BinNoMin && 0<SearchMs_BinNoMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_BinNoMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.BinNo >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_BinNoMax && 0<SearchMs_BinNoMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_BinNoMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.BinNo <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_MsNoMin && 0<SearchMs_MsNoMin.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_MsNoMin.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.MsNo >= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_MsNoMax && 0<SearchMs_MsNoMax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_MsNoMax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.MsNo <= ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_InvoiceWHCD && 0<SearchMs_InvoiceWHCD.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_InvoiceWHCD.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.InvoiceWHCD = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_InvoiceWHName && 0<SearchMs_InvoiceWHName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_InvoiceWHName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " IWH.WHName like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_cl_cd && 0<SearchMs_cl_cd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_cl_cd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.cl_cd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchMs_OkuriNo && 0<SearchMs_OkuriNo.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchMs_OkuriNo.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT021_HAISHA_MS.OkuriNo = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriCd && 0<SearchNiokuriCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NiokuriCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriDepartmentCd && 0<SearchNiokuriDepartmentCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriDepartmentCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NiokuriDepartmentCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriName && 0<SearchNiokuriName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NiokuriName01 like ?";
				sql = sql + " or KT0010_OKURI_HD.NiokuriName02 like ?";
				sql = sql + " or KT0010_OKURI_HD.NiokuriName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriPost && 0<SearchNiokuriPost.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriPost.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NiokuriPost like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriAdd && 0<SearchNiokuriAdd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriAdd.size();i++){
				sql = sql + "CONCAT (KT0010_OKURI_HD.NiokuriAdd01,KT0010_OKURI_HD.NiokuriAdd02,KT0010_OKURI_HD.NiokuriAdd03) like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNioKuriTel && 0<SearchNioKuriTel.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNioKuriTel.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NioKuriTel like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNioKuriFax && 0<SearchNioKuriFax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNioKuriFax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NioKuriFax like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNioKuriMail && 0<SearchNioKuriMail.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNioKuriMail.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NioKuriMail like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchNiokuriMunicCd && 0<SearchNiokuriMunicCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchNiokuriMunicCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.NiokuriMunicCd like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliCd && 0<SearchDeliCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchClDeliCd && 0<SearchClDeliCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchClDeliCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.ClDeliCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliDepartmentCd && 0<SearchDeliDepartmentCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliDepartmentCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliDepartmentCd = ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliName && 0<SearchDeliName.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliName.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliName01 like ?";
				sql = sql + " or KT0010_OKURI_HD.DeliName02 like ?";
				sql = sql + " or KT0010_OKURI_HD.DeliName03 like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliPost && 0<SearchDeliPost.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliPost.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliPost like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliAdd && 0<SearchDeliAdd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliAdd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  CONCAT (KT0010_OKURI_HD.DeliAdd01,KT0010_OKURI_HD.DeliAdd02,KT0010_OKURI_HD.DeliAdd03) like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliTel && 0<SearchDeliTel.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliTel.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliTel like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliFax && 0<SearchDeliFax.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliFax.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliFax like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliMail && 0<SearchDeliMail.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliMail.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliMail like ?";
			}
			sql = sql + ")\n";
		}
		if(null!=SearchDeliMunicCd && 0<SearchDeliMunicCd.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<SearchDeliMunicCd.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + " KT0010_OKURI_HD.DeliMunicCd like ?";
			}
			sql = sql + ")\n";
		}
		
		
		
		/*	
		ArrayList<Integer> SearchMs_Status,
		ArrayList<Integer> SearchMs_FG01,
		ArrayList<Integer> SearchMs_FG02,
		ArrayList<Integer> SearchMs_FG03,
		ArrayList<Integer> SearchMs_FG04,
		ArrayList<Integer> SearchMs_FG05,
		ArrayList<String> SearchMs_Com,
		ArrayList<String> SearchMs_Com01,
		ArrayList<String> SearchMs_Com02,
		ArrayList<String> SearchMs_Com03,
		ArrayList<String> SearchMs_Com04,
		ArrayList<String> SearchMs_Com05,
		ArrayList<String> SearchMs_EntryDateStr,
		ArrayList<String> SearchMs_EntryDateEnd,
		ArrayList<String> SearchMs_UpdateDateStr,
		ArrayList<String> SearchMs_UpdateDateEnd,
		ArrayList<String> SearchMs_EntryUser,
		ArrayList<String> SearchMs_UpdateUser,
		
		
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		if(null!= && 0<.size()){
			SearchKick = true;
			sql = sql + " and(";
			for(int i=0;i<.size();i++){
				if(0<i){sql = sql + " or ";}
				sql = sql + "  = ?";
			}
			sql = sql + ")\n";
		}
		
		
		*/
		
		
		
		
		
		
		sql = sql + "order by KT020_HAISHA_HD.PlanDate,KT020_HAISHA_HD.DeliWHCD,KT020_HAISHA_HD.DeliCompCd,"
				+ "KT020_HAISHA_HD.CarCd,KT020_HAISHA_HD.DriverCd,KT020_HAISHA_HD.DriverCd,"
				+ "KT020_HAISHA_HD.HaishaNo,KT021_HAISHA_MS.BinNo,KT021_HAISHA_MS.MsNo \n";
		
		
		
		
		
		
		
		
		return Rt;
	}
}