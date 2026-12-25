import java.util.ArrayList;

public class B100_DefaultVariableWarehouse{
	//倉庫決定時に初期値として１件以上欲しい情報を作成する
	public static void DefaultVariableWarehouse(String WhCd) {
		if(null==WhCd) {WhCd="";}
		
		//倉庫マスタ取得
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchWHName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchPTMSCD = new ArrayList<String>();
		boolean AllSearch = false;
		
		SearchWHCD.add(WhCd);
		
		Object[][] WhMstRt = M100_WhMstRt.WhMstRt(
					SearchWHCD, SearchWHName, SearchPost,
					SearchAdd, SearchTel, SearchFax, SearchMail,
					SearchCom, SearchPTMSCD,
					AllSearch);
		
		if(null!=WhMstRt && 0<WhMstRt.length) {
			DefaultClCreate(WhCd);
			DefaultCourse(WhCd);
		}
	}
	
	//倉庫マスタ新規登録更新を行う
	public static String RenewAndCreateWh(
			String GetWHCD,		//倉庫コード
			String GetWHName,	//拠点倉庫名
			String GetPost,		//拠点倉庫郵便番号
			String GetAdd01,	//拠点倉庫住所1
			String GetAdd02,	//拠点倉庫住所2
			String GetTel,		//拠点倉庫電話
			String GetFax,		//拠点倉庫FAX
			String GetMail,		//拠点倉庫MAIL
			String GetCom01,	//コメント１
			String GetCom02,	//コメント２
			String GetCom03,	//コメント３
			String GetPTMSCD	//基幹SysCD
			) {
		
		if(null==GetWHCD){GetWHCD="";}		//倉庫コード
		if(null==GetWHName){GetWHName="";}	//拠点倉庫名
		if(null==GetPost){GetPost="";}		//拠点倉庫郵便番号
		if(null==GetAdd01){GetAdd01="";}	//拠点倉庫住所1
		if(null==GetAdd02){GetAdd02="";}	//拠点倉庫住所2
		if(null==GetTel){GetTel="";}		//拠点倉庫電話
		if(null==GetFax){GetFax="";}		//拠点倉庫FAX
		if(null==GetMail){GetMail="";}		//拠点倉庫MAIL
		if(null==GetCom01){GetCom01="";}	//コメント１
		if(null==GetCom02){GetCom02="";}	//コメント２
		if(null==GetCom03){GetCom03="";}	//コメント３
		if(null==GetPTMSCD){GetPTMSCD="";}	//基幹SysCD
		
		if(null==GetWHCD||"".equals(GetWHCD)) {
			GetWHCD = M100_WhMstRt.NewWhCdGet(1)[0];
		}
		
		String[][] field_name = new String[16][3];
		String[][] entry_data = new String[1][16];
		String[] judg_field = new String[1];
		String[][] judg_data = new String[1][1];
		
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		Object[][] SetString = {
				 {"WHCD"		,"1","1","Key"	,GetWHCD}		//倉庫コード
				,{"WHName"		,"1","1",""		,GetWHName}		//拠点倉庫名
				,{"Post"		,"1","1",""		,GetPost}		//拠点倉庫郵便番号
				,{"Add01"		,"1","1",""		,GetAdd01}		//拠点倉庫住所1
				,{"Add02"		,"1","1",""		,GetAdd02}		//拠点倉庫住所2
				,{"Tel"			,"1","1",""		,GetTel}		//拠点倉庫電話
				,{"Fax"			,"1","1",""		,GetFax}		//拠点倉庫FAX
				,{"Mail"		,"1","1",""		,GetMail}		//拠点倉庫MAIL
				,{"Com01"		,"1","1",""		,GetCom01}		//コメント１
				,{"Com02"		,"1","1",""		,GetCom02}		//コメント２
				,{"Com03"		,"1","1",""		,GetCom03}		//コメント３
				,{"PTMSCD"		,"1","1",""		,GetPTMSCD}		//基幹システム連携用事業所CD
				,{"EntryDate"	,"1","0",""		,now_dtm}		//データ登録日時
				,{"UpdateDate"	,"1","1",""		,now_dtm}		//データ更新日時
				,{"EntryUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//登録者コード
				,{"UpdateUser"	,"1","1",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//更新者コード
				};
		String tgt_table = "KM0010_WHMST";
		String TgtDB = "NANKO";
		int non_msg_fg = 1;
		
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		B100_DefaultVariable.WhList();
		
		DefaultVariableWarehouse(GetWHCD);
		
		return GetWHCD;
	}
	
	public static void DefaultClCreate(String WhCd) {
		//倉庫に荷主が設定されていない場合用に荷主グループClGp000配下で荷主を一つ作る
		//※ログイン時に荷主が居ないと困るので呼び出されるためPublic
		if(null==WhCd) {WhCd="";}
		
		//倉庫マスタ取得
		ArrayList<String> SearchWHCD = new ArrayList<String>();
		ArrayList<String> SearchWHName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchPTMSCD = new ArrayList<String>();
		boolean AllSearch = false;
		
		SearchWHCD.add(WhCd);
		
		Object[][] WhMstRt = M100_WhMstRt.WhMstRt(
					SearchWHCD, SearchWHName, SearchPost,
					SearchAdd, SearchTel, SearchFax, SearchMail,
					SearchCom, SearchPTMSCD,
					AllSearch);
		
		
		if(null!=WhMstRt && 0<WhMstRt.length) {
			//倉庫が担当する荷主が存在しない場合荷主作る
			ArrayList<String> SearchClGpCD = new ArrayList<String>();
			ArrayList<String> SearchCLCD = new ArrayList<String>();
			ArrayList<String> SearchCLName = new ArrayList<String>();
			SearchPost = new ArrayList<String>();
			ArrayList<String> searchAdd = new ArrayList<String>();
			SearchTel = new ArrayList<String>();
			SearchFax = new ArrayList<String>();
			SearchMail = new ArrayList<String>();
			SearchCom = new ArrayList<String>();
			SearchWHCD = new ArrayList<String>();
			AllSearch = false;
			
			SearchWHCD.add(WhCd);
			
			Object[][] ClMstRt = M100_ClMstRt.ClMstRt(
						SearchClGpCD,SearchCLCD,SearchCLName,SearchPost,searchAdd,
						SearchTel,SearchFax,SearchMail, SearchCom,SearchWHCD,AllSearch);
			
			if(0>=ClMstRt.length) {
		    	//新規荷主コードを採番
				String GetClCd = M100_ClMstRt.NewClCdGet(1)[0];
				
				String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
				
				Object[][] SetString = {
						 {"cl_cd"		,"1","0","Key"	,GetClCd}																//荷主CD
						,{"ClGpCD"		,"1","0",""		,"ClGp000"}																//荷主グループCD
						,{"WHCD"		,"1","0",""		,""+WhMstRt[0][M100_WhMstRt.ColNoWHCD]}								//担当倉庫
						,{"CLName01"	,"1","0",""		,"高天原ホールディングス"+WhMstRt[0][M100_WhMstRt.ColNoWHName]+"支店"}	//荷主表記名
						,{"CLName02"	,"1","0",""		,WhMstRt[0][M100_WhMstRt.ColNoWHName]+"初期設定荷主"}					//荷主正式名
						,{"CLName03"	,"1","0",""		,"TMGHD"+WhMstRt[0][M100_WhMstRt.ColNoWHName]+"初期設定荷主"}			//荷主略名
						,{"Post"		,"1","0",""		,"5160023"}																//郵便番号
						,{"Add01"		,"1","0",""		,"三重県伊勢市"}														//住所1
						,{"Add02"		,"1","0",""		,"宇治館町１"}															//住所2
						,{"Add03"		,"1","0",""		,""}																	//住所3
						,{"Tel"			,"1","0",""		,"0596241111"}															//電話番号
						,{"Fax"			,"1","0",""		,""}																	//FAX
						,{"Mail"		,"1","0",""		,""}																	//メールアドレス
						,{"Com01"		,"1","0",""		,""}																	//コメント1
						,{"Com02"		,"1","0",""		,""}																	//コメント2
						,{"Com03"		,"1","0",""		,""}																	//コメント3
						,{"ShimeDate"	,"1","0",""		,"99"}																	//運賃締日
						,{"ShimeBasis"	,"1","0",""		,"0"}																	//請求基準
						,{"EntryDate"	,"1","0",""		,now_dtm}																//データ登録日時
						,{"UpdateDate"	,"1","0",""		,now_dtm}																//データ更新日時
						,{"EntryUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者コード
						,{"UpdateUser"	,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者コード
						,{"PTMSCD"		,"1","0",""		,""}																	//基幹システム連携用荷主コード
						};
				String tgt_table = "KM0030_CLIENTMST";
				String TgtDB = "NANKO";
				int non_msg_fg = 1;
				
				A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
				B100_DefaultVariable.ClList();
			}
		}
	}
	
	private static void DefaultCourse(String WhCd) {
		//JIS市区町村ベースの配送コースマスタ作る
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		String tgt_table = "KM0122_CourseGlpMST";
		String TgtDB = "NANKO";
		int non_msg_fg = 1;
		Object[][] SetString = {
				 {"WhCd"			,"1","0","Key"	,WhCd}				//出発倉庫コード
				,{"CourseGpCd"		,"1","0","Key"	,"JIS"}				//コースグループコード
				,{"CourseGpName"	,"1","0",""		,"JISでコース設定"}	//コースグループ名
				,{"EntryDate"		,"1","0",""		,now_dtm}			//登録日
				,{"UpdateDate"		,"1","0",""		,now_dtm}			//更新日
				,{"EntryUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//登録者
				,{"UpdateUser"		,"1","0",""		,"(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}		//更新者
				};
		A100_InsertUpdateSQL.InsertUpdateOneRecord(SetString,tgt_table,TgtDB,non_msg_fg);
		
		//郵便番号マスタから市区町村マスタ取得
		ArrayList<String> SearchName = new ArrayList<String>();
		ArrayList<String> SearchMunicipalityCd = new ArrayList<String>();
		boolean AllSearch = true;
		
		Object[][] MunicipalityRt = M100_PostMstRt.MunicipalityRt(
																SearchName,
																SearchMunicipalityCd,
																AllSearch);
		if(0<MunicipalityRt.length) {
			String[] SetWhCd				= new String[MunicipalityRt.length];	//出荷倉庫コード
			String[] SetCourseGpCd			= new String[MunicipalityRt.length];	//コースグループコード
			String[] SetCourseCd			= new String[MunicipalityRt.length];	//コースCd
			String[] SetCourseName			= new String[MunicipalityRt.length];	//コース名
			String[] SetDriverWhCd			= new String[MunicipalityRt.length];	//倉庫コード
			String[] SetDriverCompanyCd		= new String[MunicipalityRt.length];	//運送会社CD
			String[] SetDriverCd			= new String[MunicipalityRt.length];	//乗務員CD
			String[] SetSetBinNo			= new String[MunicipalityRt.length];	//二次配車時にセットする便NO
			String[] SetEntryDate			= new String[MunicipalityRt.length];	//登録日
			String[] SetUpdateDate			= new String[MunicipalityRt.length];	//更新日
			String[] SetEntryUser			= new String[MunicipalityRt.length];	//登録者
			String[] SetUpdateUser			= new String[MunicipalityRt.length];	//更新者
			String[] SetOnePitOneDeliveryFg	= new String[MunicipalityRt.length];	//ピット割付フラグ
			String[] SetDeliCd				= new String[MunicipalityRt.length];	//届先Cd
			String[] SetCourseOrder			= new String[MunicipalityRt.length];	//コース配送順序
			
			
			for(int i=0;i<MunicipalityRt.length;i++) {
				String GetPREFECTURES		= (String)MunicipalityRt[i][M100_PostMstRt.ColMunicipalityRtPREFECTURES];			//県
				String GetMUNICI01			= (String)MunicipalityRt[i][M100_PostMstRt.ColMunicipalityRtMUNICI01];				//市区町村
				String GetMUNICIPALITY_CD	= (String)MunicipalityRt[i][M100_PostMstRt.ColMunicipalityRtMUNICIPALITY_CD];		//市区町村CD
				
				SetWhCd[i]					= WhCd;
				SetCourseGpCd[i]			= "JIS";
				SetCourseCd[i]				= GetMUNICIPALITY_CD;
				SetCourseName[i]			= GetPREFECTURES+GetMUNICI01;
				SetDriverWhCd[i]			= "";
				SetDriverCompanyCd[i]		= "";
				SetDriverCd[i]				= "";
				SetSetBinNo[i]				= "1";
				SetEntryDate[i]				= now_dtm;
				SetUpdateDate[i]			= now_dtm;
				SetEntryUser[i]				= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
				SetUpdateUser[i]			= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
				SetOnePitOneDeliveryFg[i]	= "0";
				SetDeliCd[i]				= GetMUNICIPALITY_CD;
				SetCourseOrder[i]			= "0";
			}
			
			
			String Course_tgt_table = "KM0123_CourseMST";
			String Course_TgtDB = "NANKO";
			int Course_non_msg_fg = 1;
			
			Object[][] Course_SetString = {
					 {"WhCd"					,"1","0","Key"	,SetWhCd}					//出荷倉庫コード
					,{"CourseGpCd"				,"1","0","Key"	,SetCourseGpCd}				//コースグループコード
					,{"CourseCd"				,"1","0","Key"	,SetCourseCd}				//コースCd
					,{"CourseName"				,"1","0",""		,SetCourseName}				//コース名
					,{"DriverWhCd"				,"1","0",""		,SetDriverWhCd}				//倉庫コード
					,{"DriverCompanyCd"			,"1","0",""		,SetDriverCompanyCd}		//運送会社CD
					,{"DriverCd"				,"1","0",""		,SetDriverCd}				//乗務員CD
					,{"SetBinNo"				,"1","0",""		,SetSetBinNo}				//二次配車時にセットする便NO
					,{"EntryDate"				,"1","0",""		,SetEntryDate}				//登録日
					,{"UpdateDate"				,"1","0",""		,SetUpdateDate}				//更新日
					,{"EntryUser"				,"1","0",""		,SetEntryUser}				//登録者
					,{"UpdateUser"				,"1","0",""		,SetUpdateUser}				//更新者
					,{"OnePitOneDeliveryFg"		,"1","0",""		,SetOnePitOneDeliveryFg}	//ピット割付フラグ
					};
			A100_InsertUpdateSQL.InsertUpdateSomeRecord(Course_SetString, Course_tgt_table, Course_TgtDB, Course_non_msg_fg);
			
			String CourseDelivery_tgt_table = "KM0124_CourseDeliveryMST";
			String CourseDelivery_TgtDB = "NANKO";
			int CourseDelivery_non_msg_fg = 1;
			
			Object[][] CourseDelivery_SetString = {
					 {"WhCd"					,"1","0","Key"	,SetWhCd}					//出荷倉庫コード
					,{"CourseGpCd"				,"1","0","Key"	,SetCourseGpCd}				//コースグループコード
					,{"CourseCd"				,"1","0",""		,SetCourseCd}				//コースCd
					,{"DeliCd"					,"1","0","Key"	,SetDeliCd}					//届先Cd
					,{"EntryDate"				,"1","0",""		,SetEntryDate}				//登録日
					,{"UpdateDate"				,"1","0",""		,SetUpdateDate}				//更新日
					,{"EntryUser"				,"1","0",""		,SetEntryUser}				//登録者
					,{"UpdateUser"				,"1","0",""		,SetUpdateUser}				//更新者
					,{"CourseOrder"				,"1","0",""		,SetCourseOrder}			//コース配送順序
					};
			A100_InsertUpdateSQL.InsertUpdateSomeRecord(CourseDelivery_SetString, CourseDelivery_tgt_table, CourseDelivery_TgtDB, CourseDelivery_non_msg_fg);
		}
	}
}