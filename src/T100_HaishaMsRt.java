import java.util.ArrayList;

public class T100_HaishaMsRt{
	/*
	static final int ColDeliWHCD ,\n"			//配達倉庫CD
	static final int ColDeliWHName ,\n"			//配達倉庫名
	static final int ColHaishaNo ,\n"			//配車番号
	static final int ColPlanDate ,\n"			//出荷予定日
	static final int ColShipDate ,\n"			//出荷実績日
	static final int ColSPPlanDate ,\n"			//着日指定
	static final int ColSPDate ,\n"				//着日実績
	static final int ColTotalWeight ,\n"			//荷物重量
	static final int ColTotalSize ,\n"			//荷物サイズ
	static final int ColTotalQty ,\n"			//個口数
	static final int ColDeliveryTypeCd ,\n"		//運送タイプ01
	static final int ColDeliTypeName ,\n"		//運送タイプ名01
	static final int ColDeliveryTypeCd02 ,\n"	//運送タイプ02
	static final int ColDeliTypeName02 ,\n"		//運送タイプ名02
	static final int ColDeliveryTypeCd03 ,\n"	//運送タイプ03
	static final int ColDeliTypeName03 ,\n"		//運送タイプ名03
	static final int ColDeliveryTypeCd04 ,\n"	//運送タイプ04
	static final int ColDeliTypeName04 ,\n"		//運送タイプ名04
	static final int ColDeliveryTypeCd05 ,\n"	//運送タイプ05
	static final int ColDeliTypeName05 ,\n"		//運送タイプ名05
	static final int ColDeliCompCd ,\n"			//配送_会社CD
	static final int ColDeliCompName ,\n"		//配送_会社名
	static final int ColShippingCompanyName01,\n"	//運送会社表記名
	static final int ColShippingCompanyName02,\n"	//運送会社正式名
	static final int ColShippingCompanyName03,\n"	//運送会社略名
	static final int ColCarCd ,\n"				//車輛CD
	static final int ColCarName ,\n"				//車輛名
	static final int ColCarName01,\n"		//車輛表記名
	static final int ColCarName02,\n"		//車輛正式名
	static final int ColCarName03,\n"		//車輛略名
	static final int ColDriverCd ,\n"			//乗務員CD
	static final int ColDriverName ,\n"			//乗務員名
	static final int ColUserName01,\n"		//乗務員名1
	static final int ColUserName02,\n"		//乗務員名2
	static final int ColUserName03,\n"		//乗務員名3
	static final int ColStatus ,\n"				//状況
	static final int ColTaxFg ,\n"				//税区分
	static final int ColTaxRate ,\n"				//税率
	static final int ColDeliPay ,\n"				//運賃
	static final int ColAddDeliPay01 ,\n"		//付帯費用1
	static final int ColAddDeliPay02 ,\n"		//付帯費用2
	static final int ColAddDeliPay03 ,\n"		//付帯費用3
	static final int ColHaighWayPay01 ,\n"		//実費精算分1（内税）
	static final int ColHaighWayPay02 ,\n"		//実費精算分2（内税）
	static final int ColConsumptionTax ,\n"		//消費税
	static final int ColWithOutTaxTotal ,\n"		//税別合計金額
	static final int ColTotalPay ,\n"			//税込請求額合計
	static final int ColPayFixFG ,\n"			//金額確定フラグ
	static final int ColPayFixDate,\n"			//金額確定日時
	static final int ColInvoiceStatus ,\n"		//支払通知ステータス
	static final int ColChildrenFG ,\n"			//赤黒区分
	static final int ColParentHaishaNo ,\n"		//親伝票番号
	static final int ColMs_DeliWHCD ,\n"			//配達倉庫CD
	static final int ColMs_HaishaNo ,\n"			//配車番号
	static final int ColMs_BinNo ,\n"			//便番号
	static final int ColMs_MsNo ,\n"				//明細番号
	static final int ColMs_InvoiceWHCD ,\n"		//請求倉庫CD
	static final int ColDeliWHName ,\n"			//請求倉庫名
	static final int ColMs_cl_cd ,\n"			//荷主CD
	static final int ColMs_OkuriNo ,\n"			//送り状番号
	static final int ColNiokuriCd,\n"			//荷送人コード
	static final int ColNiokuriDepartmentCd,\n"	//荷送人部署CD
	static final int ColNiokuriName01,\n"		//荷送人名01
	static final int ColNiokuriName02,\n"		//荷送人名02
	static final int ColNiokuriName03,\n"		//荷送人名03
	static final int ColNiokuriPost,\n"			//荷送人郵便番号
	static final int ColNiokuriAdd01,\n"			//荷送人住所01
	static final int ColNiokuriAdd02,\n"			//荷送人住所02
	static final int ColNiokuriAdd03,\n"			//荷送人住所03
	static final int ColNioKuriTel,\n"			//荷送人TEL
	static final int ColNioKuriFax,\n"			//荷送人FAX
	static final int ColNioKuriMail,\n"			//荷送人MAIL
	static final int ColNiokuriMunicCd,\n"		//荷送人市区町村CD
	static final int ColDeliCd,\n"				//荷届先コード
	static final int ColClDeliCd,\n"				//荷主荷届先コード
	static final int ColDeliDepartmentCd,\n"		//部署CD
	static final int ColDeliName01,\n"			//荷届先名01
	static final int ColDeliName02,\n"			//荷届先名02
	static final int ColDeliName03,\n"			//荷届先名03
	static final int ColDeliPost,\n"				//荷届先郵便番号
	static final int ColDeliAdd01,\n"			//荷届先住所01
	static final int ColDeliAdd02,\n"			//荷届先住所02
	static final int ColDeliAdd03,\n"			//荷届先住所03
	static final int ColDeliTel,\n"				//荷届先TEL
	static final int ColDeliFax,\n"				//荷届先FAX
	static final int ColDeliMail,\n"				//荷届先MAIL
	static final int ColDeliMunicCd,\n"			//荷届先市区町村CD
	static final int ColMs_Status ,\n"			//配達状況
	static final int ColMs_FG01 ,\n"				//フラグ01
	static final int ColMs_FG02 ,\n"				//フラグ02
	static final int ColMs_FG03 ,\n"				//フラグ03
	static final int ColMs_FG04 ,\n"				//フラグ04
	static final int ColMs_FG05 ,\n"				//フラグ05
	static final int ColMs_Com01 ,\n"			//コメント01
	static final int ColMs_Com02 ,\n"			//コメント02
	static final int ColMs_Com03 ,\n"			//コメント03
	static final int ColMs_Com04 ,\n"			//コメント04
	static final int ColMs_Com05 ,\n"			//コメント05
	static final int ColMs_EntryDate ,\n"		//登録日時
	static final int ColMs_UpdateDate ,\n"		//更新日時
	static final int ColMs_EntryUser ,\n"		//登録者
	static final int ColMs_UpdateUser  \n"		//更新者
	*/
	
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
	static final int ColSearchTaxRate 					= 25;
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
				/*
				 {"ColDeliWHCD"				,ColDeliWHCD				,"String"		"配達倉庫CD"			,""	}
				,{"DeliWHName"				,ColDeliWHName				,"String"		"配達倉庫名"			,""	}
				,{"HaishaNo"				,ColHaishaNo				,"String"		"配車番号"				,""	}
				,{"PlanDate"				,ColPlanDate				,"Date"			"出荷予定日"			,""	}
				,{"ShipDate"				,ColShipDate				,"DateTime"		"出荷実績日"			,""	}
				,{"SPPlanDate"				,ColSPPlanDate				,"Date"			"着日指定"				,""	}
				,{"SPDate"					,ColSPDate					,"DateTime"		"着日実績"				,""	}
				,{"TotalWeight"				,ColTotalWeight				,"float"		"荷物重量"				,""	}
				,{"TotalSize"				,ColTotalSize				,"float"		"荷物サイズ"			,""	}
				,{"TotalQty"				,ColTotalQty				,"int"			"個口数"				,""	}
				,{"DeliveryTypeCd"			,ColDeliveryTypeCd			,"String"		"運送タイプ01"			,""	}
				,{"DeliTypeName"			,ColDeliTypeName			,"String"		"運送タイプ名01"		,""	}
				,{"DeliveryTypeCd02"		,ColDeliveryTypeCd02		,"String"		"運送タイプ02"			,""	}
				,{"DeliTypeName02"			,ColDeliTypeName02			,"String"		"運送タイプ名02"		,""	}
				,{"DeliveryTypeCd03"		,ColDeliveryTypeCd03		,"String"		"運送タイプ03"			,""	}
				,{"DeliTypeName03"			,ColDeliTypeName03			,"String"		"運送タイプ名03"		,""	}
				,{"DeliveryTypeCd04"		,ColDeliveryTypeCd04		,"String"		"運送タイプ04"			,""	}
				,{"DeliTypeName04"			,ColDeliTypeName04			,"String"		"運送タイプ名04"		,""	}
				,{"DeliveryTypeCd05"		,ColDeliveryTypeCd05		,"String"		"運送タイプ05"			,""	}
				,{"DeliTypeName05"			,ColDeliTypeName05			,"String"		"運送タイプ名05"		,""	}
				,{"DeliCompCd"				,ColDeliCompCd				,"String"		"配送_会社CD"			,""	}
				,{"DeliCompName"			,ColDeliCompName			,"String"		"配送_会社名"			,""	}
				,{"ShippingCompanyName01"	,ColShippingCompanyName01	,"String"		"運送会社表記名"		,""	}
				,{"ShippingCompanyName02"	,ColShippingCompanyName02	,"String"		"運送会社正式名"		,""	}
				,{"ShippingCompanyName03"	,ColShippingCompanyName03	,"String"		"運送会社略名"			,""	}
				,{"CarCd"					,ColCarCd					,"String"		"車輛CD"				,""	}
				,{"CarName"					,ColCarName					,"String"		"車輛名"				,""	}
				,{"CarName01"				,ColCarName01				,"String"		"車輛表記名"			,""	}
				,{"CarName02"				,ColCarName02				,"String"		"車輛正式名"			,""	}
				,{"CarName03"				,ColCarName03				,"String"		"車輛略名"				,""	}
				,{"DriverCd"				,ColDriverCd				,"String"		"乗務員CD"				,""	}
				,{"DriverName"				,ColDriverName				,"String"		"乗務員名"				,""	}
				,{"UserName01"				,ColUserName01				,"String"		"乗務員名1"				,""	}
				,{"UserName02"				,ColUserName02				,"String"		"乗務員名2"				,""	}
				,{"UserName03"				,ColUserName03				,"String"		"乗務員名3"				,""	}
				,{"Status"					,ColStatus					,"int"			"状況"					,""	}
				,{"TaxFg"					,ColTaxFg					,"int"			"税区分"				,""	}
				,{"TaxRate"					,ColTaxRate					,"int"			"税率"					,""	}
				,{"DeliPay"					,ColDeliPay					,"int"			"運賃"					,""	}
				,{"AddDeliPay01"			,ColAddDeliPay01			,"int"			"付帯費用1"				,""	}
				,{"AddDeliPay02"			,ColAddDeliPay02			,"int"			"付帯費用2"				,""	}
				,{"AddDeliPay03"			,ColAddDeliPay03			,"int"			"付帯費用3"				,""	}
				,{"HaighWayPay01"			,ColHaighWayPay01			,"int"			"実費精算分1（内税）"	,""	}
				,{"HaighWayPay02"			,ColHaighWayPay02			,"int"			"実費精算分2（内税）"	,""	}
				,{"ConsumptionTax"			,ColConsumptionTax			,"int"			"消費税"				,""	}
				,{"WithOutTaxTotal"			,ColWithOutTaxTotal			,"int"			"税別合計金額"			,""	}
				,{"TotalPay"				,ColTotalPay				,"int"			"税込請求額合計"		,""	}
				,{"PayFixFG"				,ColPayFixFG				,"int"			"金額確定フラグ"		,""	}
				,{"PayFixDate"				,ColPayFixDate				,"DateTime"		"金額確定日時"			,""	}
				,{"InvoiceStatus"			,ColInvoiceStatus			,"int"			"支払通知ステータス"	,""	}
				,{"ChildrenFG"				,ColChildrenFG				,"int"			"赤黒区分"				,""	}
				,{"ParentHaishaNo"			,ColParentHaishaNo			,"String"		"親伝票番号"			,""	}
				,{"Ms_DeliWHCD"				,ColMs_DeliWHCD				,"String"		"配達倉庫CD"			,"Key"	}
				,{"Ms_HaishaNo"				,ColMs_HaishaNo				,"String"		"配車番号"				,"Key"	}
				,{"Ms_BinNo"				,ColMs_BinNo				,"int"			"便番号"				,"Key"	}
				,{"Ms_MsNo"					,ColMs_MsNo					,"int"			"明細番号"				,"Key"	}
				,{"Ms_InvoiceWHCD"			,ColMs_InvoiceWHCD			,"String"		"請求倉庫CD"			,""		}
				,{"DeliWHName"				,ColDeliWHName				,"String"		"請求倉庫名"	,""	}
				,{"Ms_cl_cd"				,ColMs_cl_cd				,"String"		"荷主CD
				,{"Ms_OkuriNo"				,ColMs_OkuriNo				,"String"		"送り状番号
				,{"NiokuriCd"				,ColNiokuriCd				,"String"		"荷送人コード
				,{"NiokuriDepartmentCd"		,ColNiokuriDepartmentCd		,"String"		"荷送人部署CD
				,{"NiokuriName01"			,ColNiokuriName01			,"String"		"荷送人名01
				,{"NiokuriName02"			,ColNiokuriName02			,"String"		"荷送人名02
				,{"NiokuriName03"			,ColNiokuriName03			,"String"		"荷送人名03
				,{"NiokuriPost"				,ColNiokuriPost				,"String"		"荷送人郵便番号
				,{"NiokuriAdd01"			,ColNiokuriAdd01			,"String"		"荷送人住所01
				,{"NiokuriAdd02"			,ColNiokuriAdd02			,"String"		"荷送人住所02
				,{"NiokuriAdd03"			,ColNiokuriAdd03			,"String"		"荷送人住所03
				,{"NioKuriTel"				,ColNioKuriTel				,"String"		"荷送人TEL
				,{"NioKuriFax"				,ColNioKuriFax				,"String"		"荷送人FAX
				,{"NioKuriMail"				,ColNioKuriMail				,"String"		"荷送人MAIL
				,{"NiokuriMunicCd"			,ColNiokuriMunicCd			,"String"		"荷送人市区町村CD
				,{"DeliCd"					,ColDeliCd					,"String"		"荷届先コード
				,{"ClDeliCd"				,ColClDeliCd				,"String"		"荷主荷届先コード
				,{"DeliDepartmentCd"		,ColDeliDepartmentCd		,"String"		"部署CD
				,{"DeliName01"				,ColDeliName01				,"String"		"荷届先名01
				,{"DeliName02"				,ColDeliName02				,"String"		"荷届先名02
				,{"DeliName03"				,ColDeliName03				,"String"		"荷届先名03
				,{"DeliPost"				,ColDeliPost				,"String"		"荷届先郵便番号
				,{"DeliAdd01"				,ColDeliAdd01				,"String"		"荷届先住所01
				,{"DeliAdd02"				,ColDeliAdd02				,"String"		"荷届先住所02
				,{"DeliAdd03"				,ColDeliAdd03				,"String"		"荷届先住所03
				,{"DeliTel"					,ColDeliTel					,"String"		"荷届先TEL
				,{"DeliFax"					,ColDeliFax					,"String"		"荷届先FAX
				,{"DeliMail"				,ColDeliMail				,"String"		"荷届先MAIL
				,{"DeliMunicCd"				,ColDeliMunicCd				,"String"		"荷届先市区町村CD
				,{"Ms_Status"				,ColMs_Status				,"String"		"配達状況
				,{"Ms_FG01"					,ColMs_FG01					,"int"			"フラグ01
				,{"Ms_FG02"					,ColMs_FG02					,"int"			"フラグ02
				,{"Ms_FG03"					,ColMs_FG03					,"int"			"フラグ03
				,{"Ms_FG04"					,ColMs_FG04					,"int"			"フラグ04
				,{"Ms_FG05"					,ColMs_FG05					,"int"			"フラグ05
				,{"Ms_Com01"				,ColMs_Com01				,"String"		"コメント01
				,{"Ms_Com02"				,ColMs_Com02				,"String"		"コメント02
				,{"Ms_Com03"				,ColMs_Com03				,"String"		"コメント03
				,{"Ms_Com04"				,ColMs_Com04				,"String"		"コメント04
				,{"Ms_Com05"				,ColMs_Com05				,"String"		"コメント05
				,{"Ms_EntryDate"			,ColMs_EntryDate			,"DateTime"		"登録日時
				,{"Ms_UpdateDate"			,ColMs_UpdateDate			,"DateTime"		"更新日時
				,{"Ms_EntryUser"			,ColMs_EntryUser			,"String"		"登録者
				,{"Ms_UpdateUser"			,ColMs_UpdateUser			,"String"		"更新者
				*/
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
		
		
		
		
		
		
		
		
		
		
		
		return Rt;
	}
}