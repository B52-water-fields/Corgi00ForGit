import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class M100_MyDriverMstRt{
	//俺の乗務員マスタ
	/*
	コピペ用
	ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
	ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
	ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用ユーザー所属倉庫コード
	ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用ユーザー所属倉庫名
	ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用ユーザー所属運送会社CD
	ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用ユーザー所属運送会社名
	ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用ユーザーCD
	ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用ユーザー名
	ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
	ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
	ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
	ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
	ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
	ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
	boolean AllSearch	= false;
	
	Object[][] MyDriverMstRt	= M100_MyDriverMstRt.MyDriverMstRt(
			 SearchMyDriverListCd
			,SearchMyDriverListName	
			,SearchUseWHCD
			,SearchUseWHName
			,SearchUseShippingCompanyCd
			,SearchUseShippingCompanyName
			,SearchUseUserCd
			,SearchUseUserName
			,SearchEntryDateStr
			,SearchEntryDateEnd
			,SearchUpdateDateStr
			,SearchUpdateDateEnd
			,SearchEntryUser
			,SearchUpdateUser
			,AllSearch
			);
			
	String GetMyDriverListCd			= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColMyDriverListCd];			//乗務員リストコード
	String GetMyDriverListName			= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColMyDriverListName];		//乗務員リスト名
	String GetUseWHCD					= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseWHCD];				//利用者所属倉庫コード
	String GetUseWHName					= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseWHName];				//利用者所属倉庫名
	String GetUseShippingCompanyCd		= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseShippingCompanyCd];	//利用者所属運送会社CD
	String GetUseShippingCompanyName	= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseShippingCompanyName];	//利用者所属運送会社名
	String GetUseUserCd					= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseUserCd];				//利用者CD
	String GetUseUserName				= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUseUserName];			//利用者名
	String GetEntryDate					= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColEntryDate];				//登録日
	String GetUpdateDate				= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUpdateDate];				//更新日
	String GetEntryUser					= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColEntryUser];				//登録者
	String GetUpdateUser				= (String)MyDriverMstRt[i][M100_MyDriverMstRt.ColUpdateUser];				//更新者
	*/
	static final int ColMyDriverListCd					=  0;
	static final int ColMyDriverListName					=  1;
	static final int ColUseWHCD							=  2;
	static final int ColUseWHName							=  3;
	static final int ColUseShippingCompanyCd				=  4;
	static final int ColUseShippingCompanyName			=  5;
	static final int ColUseUserCd							=  6;
	static final int ColUseUserName						=  7;
	static final int ColEntryDate							=  8;
	static final int ColUpdateDate						=  9;
	static final int ColEntryUser							= 10;
	static final int ColUpdateUser						= 11;
	
	
	static final int ColSearchMyDriverListCd				=  0;
	static final int ColSearchMyDriverListName			=  1;
	static final int ColSearchUseWHCD						=  2;
	static final int ColSearchUseWHName					=  3;
	static final int ColSearchUseShippingCompanyCd		=  4;
	static final int ColSearchUseShippingCompanyName	=  5;
	static final int ColSearchUseUserCd					=  6;
	static final int ColSearchUseUserName				=  7;
	static final int ColSearchEntryDateStr				=  8;
	static final int ColSearchEntryDateEnd				=  9;
	static final int ColSearchUpdateDateStr				= 10;
	static final int ColSearchUpdateDateEnd				= 11;
	static final int ColSearchEntryUser					= 12;
	static final int ColSearchUpdateUser					= 13;
	
	public static Object[][] RtMyDriverMstRt(){
		Object[][] Rt	= {
				 {"MyDriverListCd"			,ColMyDriverListCd			,"String"		,"乗務員リストコード"			,"Key"	}
				,{"MyDriverListName"		,ColMyDriverListName			,"String"		,"乗務員リスト名"				,""		}
				,{"UseWHCD"					,ColUseWHCD					,"String"		,"利用者所属倉庫コード"			,""		}
				,{"UseWHName"				,ColUseWHName					,"String"		,"利用者所属倉庫名"				,""		}
				,{"UseShippingCompanyCd"	,ColUseShippingCompanyCd		,"String"		,"利用者所属運送会社CD"			,""		}
				,{"UseShippingCompanyName"	,ColUseShippingCompanyName	,"String"		,"利用者所属運送会社名"			,""		}
				,{"UseUserCd"				,ColUseUserCd					,"String"		,"利用者CD"						,""		}
				,{"UseUserName"				,ColUseUserName				,"String"		,"利用者名"						,""		}
				,{"EntryDate"				,ColEntryDate					,"DateTime"		,"登録日"						,""		}
				,{"UpdateDate"				,ColUpdateDate				,"DateTime"		,"更新日"						,""		}
				,{"EntryUser"				,ColEntryUser					,"String"		,"登録者"						,""		}
				,{"UpdateUser"				,ColUpdateUser				,"String"		,"更新者"						,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"			,ColSearchMyDriverListCd				,""													,"乗務員リストコード"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchMyDriverListName			,""													,"乗務員リスト名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseWHCD						,B100_DefaultVariable.SearchWhList				,"利用者所属倉庫コード"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseWHName					,""													,"利用者所属倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseShippingCompanyCd		,B100_DefaultVariable.SearchShippingCompanyList	,"利用者所属運送会社CD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseShippingCompanyName	,""													,"利用者所属運送会社名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseUserCd					,""													,"利用者CD"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseUserName				,""													,"利用者名"					,""		}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateStr				,""													,"登録日"					,"開始"	}
					,{"DateTime"	,null	,"RangeEnd"			,ColSearchEntryDateEnd				,""													,"登録日"					,"終了"	}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchUpdateDateStr				,""													,"更新日"					,"開始"	}
					,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateEnd				,""													,"更新日"					,"終了"	}
					,{"String"		,null	,"Partial"			,ColSearchEntryUser					,""													,"登録者"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchUpdateUser					,""													,"更新者"					,""		}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	public static Object[][] MyDriverMstRt(
			 ArrayList<String> SearchMyDriverListCd				//乗務員リストコード
			,ArrayList<String> SearchMyDriverListName			//乗務員リスト名
			,ArrayList<String> SearchUseWHCD					//利用ユーザー所属倉庫コード
			,ArrayList<String> SearchUseWHName					//利用ユーザー所属倉庫名
			,ArrayList<String> SearchUseShippingCompanyCd		//利用ユーザー所属運送会社CD
			,ArrayList<String> SearchUseShippingCompanyName		//利用ユーザー所属運送会社名
			,ArrayList<String> SearchUseUserCd					//利用ユーザーCD
			,ArrayList<String> SearchUseUserName				//利用ユーザー名
			,ArrayList<String> SearchEntryDateStr				//登録日開始
			,ArrayList<String> SearchEntryDateEnd				//登録日終了
			,ArrayList<String> SearchUpdateDateStr				//更新日開始
			,ArrayList<String> SearchUpdateDateEnd				//更新日終了
			,ArrayList<String> SearchEntryUser					//登録者
			,ArrayList<String> SearchUpdateUser					//更新者
			,boolean AllSearch
			){
		Object[][] Definition = DefinitionRt();
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]) {
				case ColSearchMyDriverListCd:	
					Definition[i][1]	= SearchMyDriverListCd;
					break;
				case ColSearchMyDriverListName:	
					Definition[i][1]	= SearchMyDriverListName;
					break;
				case ColSearchUseWHCD:	
					Definition[i][1]	= SearchUseWHCD;
					break;
				case ColSearchUseWHName:	
					Definition[i][1]	= SearchUseWHName;
					break;
				case ColSearchUseShippingCompanyCd:	
					Definition[i][1]	= SearchUseShippingCompanyCd;
					break;
				case ColSearchUseShippingCompanyName:	
					Definition[i][1]	= SearchUseShippingCompanyName;
					break;
				case ColSearchUseUserCd:	
					Definition[i][1]	= SearchUseUserCd;
					break;
				case ColSearchUseUserName:	
					Definition[i][1]	= SearchUseUserName;
					break;
				case ColSearchEntryDateStr:	
					Definition[i][1]	= SearchEntryDateStr;
					break;
				case ColSearchEntryDateEnd:	
					Definition[i][1]	= SearchEntryDateEnd;
					break;
				case ColSearchUpdateDateStr:	
					Definition[i][1]	= SearchUpdateDateStr;
					break;
				case ColSearchUpdateDateEnd:	
					Definition[i][1]	= SearchUpdateDateEnd;
					break;
				case ColSearchEntryUser:	
					Definition[i][1]	= SearchEntryUser;
					break;
				case ColSearchUpdateUser:	
					Definition[i][1]	= SearchUpdateUser;
					break;
				default:
					break;
			}
		}
		
		/*
		日付系検索最小は念のため00:00:00扱い
		日付系検索項目最大は一日進めて00:00:00扱い
		検索条件の重複除去
		*/
		Definition	= B100_ArraySearchControl.SearchDefinitionControl(Definition);
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]) {
				case ColSearchMyDriverListCd:	
					SearchMyDriverListCd			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMyDriverListName:	
					SearchMyDriverListName			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseWHCD:	
					SearchUseWHCD					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseWHName:	
					SearchUseWHName					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseShippingCompanyCd:	
					SearchUseShippingCompanyCd		= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseShippingCompanyName:	
					SearchUseShippingCompanyName	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseUserCd:	
					SearchUseUserCd					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseUserName:	
					SearchUseUserName				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryDateStr:	
					SearchEntryDateStr				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryDateEnd:	
					SearchEntryDateEnd				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateStr:	
					SearchUpdateDateStr				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateEnd:	
					SearchUpdateDateEnd				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryUser:	
					SearchEntryUser					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateUser:	
					SearchUpdateUser				= (ArrayList<String>)Definition[i][1];
					break;
				default:
					break;
			}
		}
		
		Object[][] MyDriverListRtMain	=MyDriverMstRtMain(
				 	 SearchMyDriverListCd				//乗務員リストコード
					,SearchMyDriverListName				//乗務員リスト名
					,SearchUseWHCD						//利用ユーザー所属倉庫コード
					,SearchUseWHName					//利用ユーザー所属倉庫名
					,SearchUseShippingCompanyCd			//利用ユーザー所属運送会社CD
					,SearchUseShippingCompanyName		//利用ユーザー所属運送会社名
					,SearchUseUserCd					//利用ユーザーCD
					,SearchUseUserName					//利用ユーザー名
					,SearchEntryDateStr					//登録日開始
					,SearchEntryDateEnd					//登録日終了
					,SearchUpdateDateStr				//更新日開始
					,SearchUpdateDateEnd				//更新日終了
					,SearchEntryUser					//登録者
					,SearchUpdateUser					//更新者
					,AllSearch
					);
		return MyDriverListRtMain;
	}
	
	
	
	private static Object[][] MyDriverMstRtMain(
			 ArrayList<String> SearchMyDriverListCd				//乗務員リストコード
			,ArrayList<String> SearchMyDriverListName			//乗務員リスト名
			,ArrayList<String> SearchUseWHCD					//利用ユーザー所属倉庫コード
			,ArrayList<String> SearchUseWHName					//利用ユーザー所属倉庫名
			,ArrayList<String> SearchUseShippingCompanyCd		//利用ユーザー所属運送会社CD
			,ArrayList<String> SearchUseShippingCompanyName		//利用ユーザー所属運送会社名
			,ArrayList<String> SearchUseUserCd					//利用ユーザーCD
			,ArrayList<String> SearchUseUserName				//利用ユーザー名
			,ArrayList<String> SearchEntryDateStr				//登録日開始
			,ArrayList<String> SearchEntryDateEnd				//登録日終了
			,ArrayList<String> SearchUpdateDateStr				//更新日開始
			,ArrayList<String> SearchUpdateDateEnd				//更新日終了
			,ArrayList<String> SearchEntryUser					//登録者
			,ArrayList<String> SearchUpdateUser					//更新者
			,boolean AllSearch
			){
		
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		Object[][] rt = new Object[0][RtMyDriverMstRt().length];
		
		String sql = "select "
				+"(KM0125_MyDriverMST.MyDriverListCd) 		as MyDriverListCd,\n"					//乗務員リストコード
				+"(KM0125_MyDriverMST.MyDriverListName) 	as MyDriverListName,\n"					//乗務員リスト名
				+"(KM0125_MyDriverMST.UseWHCD) 				as UseWHCD,\n"							//利用ユーザー所属倉庫コード
				+"(KM0010_WHMST.WHName) 					as UseWHName,\n"						//利用ユーザー所属倉庫名
				+"(KM0125_MyDriverMST.UseShippingCompanyCd) as UseShippingCompanyCd,\n"				//利用ユーザー所属運送会社CD
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01) as UseShippingCompanyName,\n"	//利用ユーザー所属運送会社名
				+"(KM0125_MyDriverMST.UseUserCd) 			as UseUserCd,\n"						//利用ユーザーCD
				+"(KM0020_USERMST.UserName01) 				as UseUserName,\n"						//利用ユーザー名
				+"(KM0125_MyDriverMST.EntryDate) 			as EntryDate,\n"						//登録日
				+"(KM0125_MyDriverMST.UpdateDate) 			as UpdateDate,\n"						//更新日
				+"(KM0125_MyDriverMST.EntryUser) 			as EntryUser,\n"						//登録者
				+"(KM0125_MyDriverMST.UpdateUser) 			as UpdateUser \n"						//更新者
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0125_MyDriverMST \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST"
				+ " on(KM0125_MyDriverMST.UseWHCD = "+"KM0010_WHMST.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST"
				+ " on(KM0125_MyDriverMST.UseShippingCompanyCd = KM0070_SHIPPINGCOMPANYMST.ShippingCompanyCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST"
				+ " on(KM0125_MyDriverMST.UseWHCD = KM0020_USERMST.WHCD"
				+ " and KM0125_MyDriverMST.UseShippingCompanyCd = KM0020_USERMST.ShippingCompanyCd"
				+ " and KM0125_MyDriverMST.UseUserCd = KM0020_USERMST.UserCd)\n"
				+ " where 1=1 \n";
		
		if(null != SearchMyDriverListCd&& SearchMyDriverListCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchMyDriverListCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.MyDriverListCd =?";
			}
			sql = sql +")\n";
		}
		if(null != SearchMyDriverListName&& SearchMyDriverListName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchMyDriverListName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.MyDriverListName like ?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseWHCD&& SearchUseWHCD.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseWHCD.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseWHCD =?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseWHName&& SearchUseWHName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseWHName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0010_WHMST.WHName like ?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseShippingCompanyCd&& SearchUseShippingCompanyCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseShippingCompanyCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseShippingCompanyCd =?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseShippingCompanyName&& SearchUseShippingCompanyName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseShippingCompanyName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName02 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseUserCd&& SearchUseUserCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseUserCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseUserCd =?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUseUserName&& SearchUseUserName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseUserName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0020_USERMST.UserName01 like ?";
				sql = sql + " or KM0020_USERMST.UserName02 like ?";
				sql = sql + " or KM0020_USERMST.UserName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null != SearchEntryDateStr&& SearchEntryDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.EntryDate >=?";
			}
			sql = sql +")\n";
		}
		if(null != SearchEntryDateEnd&& SearchEntryDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.EntryDate <=?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUpdateDateStr&& SearchUpdateDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UpdateDate >=?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUpdateDateEnd&& SearchUpdateDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UpdateDate <=?";
			}
			sql = sql +")\n";
		}
		if(null != SearchEntryUser&& SearchEntryUser.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryUser.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.EntryUser like ?";
			}
			sql = sql +")\n";
		}
		if(null != SearchUpdateUser&& SearchUpdateUser.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateUser.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UpdateUser like ?";
			}
			sql = sql +")\n";
		}
		
		sql = sql + " order by KM0125_MyDriverMST.UseWHCD,KM0125_MyDriverMST.UseShippingCompanyCd,KM0125_MyDriverMST.UseUserCd,KM0125_MyDriverMST.MyDriverListCd";
		
		//System.out.println(sql);
		
		if(SearchKick) {
			A100_DbConnect.DB_CONN("NYANKO");
			
			ResultSet rset01 = null;
			PreparedStatement stmt01 = null;
			try {
				stmt01 = A100_DbConnect.conn.prepareStatement(sql);
				int StmtCount = 0;
				
				if(null != SearchMyDriverListCd&& SearchMyDriverListCd.size()>0) {
					for(int i=0;i<SearchMyDriverListCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchMyDriverListCd.get(i)+"");
					}
				}
				if(null != SearchMyDriverListName&& SearchMyDriverListName.size()>0) {
					for(int i=0;i<SearchMyDriverListName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchMyDriverListName.get(i)+"%");
					}
				}
				if(null != SearchUseWHCD&& SearchUseWHCD.size()>0) {
					for(int i=0;i<SearchUseWHCD.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseWHCD.get(i)+"");
					}
				}
				if(null != SearchUseWHName&& SearchUseWHName.size()>0) {
					for(int i=0;i<SearchUseWHName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseWHName.get(i)+"%");
					}
				}
				if(null != SearchUseShippingCompanyCd&& SearchUseShippingCompanyCd.size()>0) {
					for(int i=0;i<SearchUseShippingCompanyCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseShippingCompanyCd.get(i)+"");
					}
				}
				if(null != SearchUseShippingCompanyName&& SearchUseShippingCompanyName.size()>0) {
					for(int i=0;i<SearchUseShippingCompanyName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
					}
				}
				if(null != SearchUseUserCd&& SearchUseUserCd.size()>0) {
					for(int i=0;i<SearchUseUserCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseUserCd.get(i)+"");
					}
				}
				if(null != SearchUseUserName&& SearchUseUserName.size()>0) {
					for(int i=0;i<SearchUseUserName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
					}
				}
				if(null != SearchEntryDateStr&& SearchEntryDateStr.size()>0) {
					for(int i=0;i<SearchEntryDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateStr.get(i)+"");
					}
				}
				if(null != SearchEntryDateEnd&& SearchEntryDateEnd.size()>0) {
					for(int i=0;i<SearchEntryDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateEnd.get(i)+"");
					}
				}
				if(null != SearchUpdateDateStr&& SearchUpdateDateStr.size()>0) {
					for(int i=0;i<SearchUpdateDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateStr.get(i)+"");
					}
				}
				if(null != SearchUpdateDateEnd&& SearchUpdateDateEnd.size()>0) {
					for(int i=0;i<SearchUpdateDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateEnd.get(i)+"");
					}
				}
				if(null != SearchEntryUser&& SearchEntryUser.size()>0) {
					for(int i=0;i<SearchEntryUser.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchEntryUser.get(i)+"%");
					}
				}
				if(null != SearchUpdateUser&& SearchUpdateUser.size()>0) {
					for(int i=0;i<SearchUpdateUser.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUpdateUser.get(i)+"%");
					}
				}
				
				rset01 = stmt01.executeQuery();
				
				rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtMyDriverMstRt());
				
				if(rset01!=null){rset01.close();}
				if(stmt01!=null){stmt01.close();}
			}catch (SQLException e) {
				e.printStackTrace();
			}finally{
				try {
					if(rset01!=null){rset01.close();}
					if(stmt01!=null){stmt01.close();}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			A100_DbConnect.close();
		}
		return rt;
	}
	
	public static String[] MyDriverListCdGet(int NeedCount) {
		ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
		ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
		ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用ユーザー所属倉庫コード
		ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用ユーザー所属倉庫名
		ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用ユーザー所属運送会社CD
		ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用ユーザー所属運送会社名
		ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用ユーザーCD
		ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用ユーザー名
		ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
		ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
		ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
		ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
		ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
		ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
		boolean AllSearch	= true;
		
		Object[][] MyDriverListRt	= M100_MyDriverMstRt.MyDriverMstRt(
				 SearchMyDriverListCd
				,SearchMyDriverListName	
				,SearchUseWHCD
				,SearchUseWHName
				,SearchUseShippingCompanyCd
				,SearchUseShippingCompanyName
				,SearchUseUserCd
				,SearchUseUserName
				,SearchEntryDateStr
				,SearchEntryDateEnd
				,SearchUpdateDateStr
				,SearchUpdateDateEnd
				,SearchEntryUser
				,SearchUpdateUser
				,AllSearch
				);
    	
    	int MaxNo = 0;
    	
    	for(int i=0;i<MyDriverListRt.length;i++) {
    		String GetMyDriverListCd			= (String)MyDriverListRt[i][M100_MyDriverMstRt.ColMyDriverListCd];			//乗務員リストコード
    		
    		if(4<(GetMyDriverListCd).length() && "ATCD".equals((GetMyDriverListCd).substring(0,4))) {
    			String WST = B100_TextControl.num_only_String(GetMyDriverListCd);
    			
    			if("".equals(WST)){WST = "0";}
				int wint = Integer.parseInt(WST);
				if(MaxNo<wint) {
					MaxNo=wint;
				}
    		}
    	}

    	String[] rt = new String[NeedCount];
    	int MaxCount = 999999999;
    	int wint = MaxCount+1;
    	String SetZero = (""+wint).substring(1,(""+wint).length());
    	for(int i=0;i<NeedCount;i++) {
    		MaxNo = MaxNo+1;
    		
	    	if(MaxCount<MaxNo) {
    			rt[i] = "ATCD"+MaxNo;
    		}else {
		    	rt[i] = SetZero+MaxNo;
		    	rt[i] = "ATCD"+rt[i].substring(rt[i].length()-SetZero.length(),rt[i].length());
    		}
    	}
    	
    	return rt;
	}
	
}