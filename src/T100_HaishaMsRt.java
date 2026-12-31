public class T100_HaishaMsRt{
	
	
	private static Object[][] HaishaMsRt(){
		
		
		
		
		
		Object[][] Rt = HaishaMsRtMain();
		
		
		
		return Rt;
	}
	
	private static Object[][] HaishaMsRtMain(){
		Object[][] Rt = new Object[0][0];
		String sql = "select "
				//ヘッダ由来
				
				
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
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KT021_HAISHA_MS "
				+ " where 1=1 \n";
		
		return Rt;
	}
}