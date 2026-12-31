public class T100_HaishaMsRt{
	
	
	private static Object[][] HaishaMsRt(){
		
		
		
		
		
		Object[][] Rt = HaishaMsRtMain();
		
		
		
		return Rt;
	}
	
	private static Object[][] HaishaMsRtMain(){
		Object[][] Rt = new Object[0][0];
		String sql = "select "
				//ヘッダ由来
				/*
				+" (KT020_HAISHA_HD.DeliWHCD) 		as  \n"		//配達倉庫コード
				+",(KT020_HAISHA_HD.HaishaNo) 		as  \n"		//配車番号
				+",(KT020_HAISHA_HD.PlanDate) 		as  \n"		//出荷予定日
				+",(KT020_HAISHA_HD.ShipDate) 		as  \n"		//出荷実績日
				+",(KT020_HAISHA_HD.SPPlanDate) 		as  \n"		//着日指定
				+",(KT020_HAISHA_HD.SPDate) 		as  \n"		//着日実績
				+",(KT020_HAISHA_HD.TotalWeight) 		as  \n"		//荷物重量
				+",(KT020_HAISHA_HD.TotalSize) 		as  \n"		//荷物サイズ"}
				+",(KT020_HAISHA_HD.TotalQty) 		as  \n"		//個口数"}
				+",(KT020_HAISHA_HD.DeliveryTypeCd) 		as  \n"		//運送タイプ01"}
				+",(KT020_HAISHA_HD.DeliTypeName) 		as  \n"		//運送タイプ名01"}
				+",(KT020_HAISHA_HD.DeliveryTypeCd02) 		as  \n"		//運送タイプ02"}
				+",(KT020_HAISHA_HD.DeliTypeName02) 		as  \n"		//運送タイプ名02"}
				+",(KT020_HAISHA_HD.DeliveryTypeCd03) 		as  \n"		//運送タイプ03"}
				+",(KT020_HAISHA_HD.DeliTypeName03) 		as  \n"		//運送タイプ名03"}
				+",(KT020_HAISHA_HD.DeliveryTypeCd04) 		as  \n"		//運送タイプ04"}
				+",(KT020_HAISHA_HD.DeliTypeName04) 		as  \n"		//運送タイプ名04"}
				+",(KT020_HAISHA_HD.DeliveryTypeCd05) 		as  \n"		//運送タイプ05"}
				+",(KT020_HAISHA_HD.DeliTypeName05) 		as  \n"		//運送タイプ名05"}
				+",(KT020_HAISHA_HD.DeliCompCd) 		as  \n"		//配送_会社CD"}
				+",(KT020_HAISHA_HD.DeliCompName) 		as  \n"		//配送_会社名"}
				+",(KT020_HAISHA_HD.CarCd) 		as  \n"		//車輛CD"}
				+",(KT020_HAISHA_HD.CarName) 		as  \n"		//車輛名"}
				+",(KT020_HAISHA_HD.DriverCd) 		as  \n"		//乗務員CD"}
				+",(KT020_HAISHA_HD.DriverName) 		as  \n"		//乗務員名"}
				+",(KT020_HAISHA_HD.Status) 		as  \n"		//状況"}
				+",(KT020_HAISHA_HD.TaxFg) 		as  \n"		//税区分"}
				+",(KT020_HAISHA_HD.axRate) 		as  \n"		//税率"}
				+",(KT020_HAISHA_HD.DeliPay) 		as  \n"		//運賃"}
				+",(KT020_HAISHA_HD.AddDeliPay01) 		as  \n"		//付帯費用1"}
				+",(KT020_HAISHA_HD.AddDeliPay02) 		as  \n"		//付帯費用2"}
				+",(KT020_HAISHA_HD.AddDeliPay03) 		as  \n"		//付帯費用3"}
				+",(KT020_HAISHA_HD.HaighWayPay01) 		as  \n"		//実費精算分1（内税）"}
				+",(KT020_HAISHA_HD.HaighWayPay02) 		as  \n"		//実費精算分2（内税）"}
				+",(KT020_HAISHA_HD.ConsumptionTax) 		as  \n"		//消費税"}
				+",(KT020_HAISHA_HD.WithOutTaxTotal) 		as WithOutTaxTotal \n"		//税別合計金額"}
				+",(KT020_HAISHA_HD.TotalPay) 		as TotalPay \n"		//税込請求額合計"}
				+",(KT020_HAISHA_HD.PayFixFG) 		as PayFixFG \n"		//金額確定フラグ"}
				+",(KT020_HAISHA_HD.PayFixDate) 		as  \n"		//金額確定日時"}
				+",(KT020_HAISHA_HD.InvoiceStatus) 		as InvoiceStatus \n"		//支払通知ステータス"}
				+",(KT020_HAISHA_HD.ChildrenFG) 		as ChildrenFG \n"		//赤黒区分"}
				+",(KT020_HAISHA_HD.ParentHaishaNo) 		as ParentHaishaNo \n"		//親伝票番号"}
				
				*/
				//明細由来
				/*
				+",(KT021_HAISHA_MS.DeliWHCD) 		as Ms_DeliWHCD \n"		//配達倉庫CD
				+",(KT021_HAISHA_MS.HaishaNo) 		as Ms_HaishaNo \n"		//配車番号
				+",(KT021_HAISHA_MS.BinNo) 			as Ms_BinNo \n"			//便番号
				+",(KT021_HAISHA_MS.MsNo) 			as Ms_MsNo \n"			//明細番号
				+",(KT021_HAISHA_MS.InvoiceWHCD) 	as Ms_InvoiceWHCD \n"	//請求倉庫CD
				+",(KT021_HAISHA_MS.cl_cd) 			as Ms_cl_cd \n"			//荷主CD
				+",(KT021_HAISHA_MS.OkuriNo) 		as Ms_OkuriNo \n"		//送り状番号
				+",(KT021_HAISHA_MS.Status) 		as Ms_Status \n"		//配達状況
				+",(KT021_HAISHA_MS.FG01) 			as Ms_FG01 \n"			//フラグ01
				+",(KT021_HAISHA_MS.FG02) 			as Ms_FG02 \n"			//フラグ02
				+",(KT021_HAISHA_MS.FG03) 			as Ms_FG03 \n"			//フラグ03
				+",(KT021_HAISHA_MS.FG04) 			as Ms_FG04 \n"			//フラグ04
				+",(KT021_HAISHA_MS.FG05) 			as Ms_FG05 \n"			//フラグ05
				+",(KT021_HAISHA_MS.Com01) 			as Ms_Com01 \n"			//コメント01
				+",(KT021_HAISHA_MS.Com02) 			as Ms_Com02 \n"			//コメント02
				+",(KT021_HAISHA_MS.Com03) 			as Ms_Com03 \n"			//コメント03
				+",(KT021_HAISHA_MS.Com04) 			as Ms_Com04 \n"			//コメント04
				+",(KT021_HAISHA_MS.Com05) 			as Ms_Com05 \n"			//コメント05
				+",(KT021_HAISHA_MS.EntryDate) 		as Ms_EntryDate \n"		//登録日時
				+",(KT021_HAISHA_MS.UpdateDate) 	as Ms_UpdateDate \n"	//更新日時
				+",(KT021_HAISHA_MS.EntryUser) 		as Ms_EntryUser \n"		//登録者
				+",(KT021_HAISHA_MS.UpdateUser) 	as Ms_UpdateUser \n"	//更新者
				
				*/
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT021_HAISHA_MS \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT020_HAISHA_HD "
				+ " on(KT021_HAISHA_MS.DeliWHCD = KT020_HAISHA_HD.DeliWHCD"
				+ " and KT021_HAISHA_MS.HaishaNo = KT020_HAISHA_HD.HaishaNo"
				+ " )\n"
				+ ""
				+ " where 1=1 \n";
		
		return Rt;
	}
}