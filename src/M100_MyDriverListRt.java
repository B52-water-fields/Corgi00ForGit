import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class M100_MyDriverListRt{
	//俺の乗務員リスト　乗務員一覧
	/*
	コピペ用
	ArrayList<String> SearchMyDriverListCd				= new ArrayList<String>();		//乗務員リストコード
	ArrayList<String> SearchMyDriverListName			= new ArrayList<String>();		//乗務員リスト名
	ArrayList<String> SearchUseWHCD						= new ArrayList<String>();		//利用者所属倉庫コード
	ArrayList<String> SearchUseWHName					= new ArrayList<String>();		//利用者所属倉庫名
	ArrayList<String> SearchUseShippingCompanyCd		= new ArrayList<String>();		//利用者所属運送会社CD
	ArrayList<String> SearchUseShippingCompanyName		= new ArrayList<String>();		//利用者所属運送会社名
	ArrayList<String> SearchUseUserCd					= new ArrayList<String>();		//利用者CD
	ArrayList<String> SearchUseUserName					= new ArrayList<String>();		//利用者名
	ArrayList<String> SearchMyDriverCd					= new ArrayList<String>();		//乗務員呼出しコード
	ArrayList<String> SearchDriverWHCD					= new ArrayList<String>();		//乗務員所属倉庫コード
	ArrayList<String> SearchDriverWHName				= new ArrayList<String>();		//乗務員所属倉庫名
	ArrayList<String> SearchDriverShippingCompanyCd		= new ArrayList<String>();		//乗務員所属運送会社CD
	ArrayList<String> SearchDriverShippingCompanyName	= new ArrayList<String>();		//乗務員所属運送会社名
	ArrayList<String> SearchDriverUserCd				= new ArrayList<String>();		//乗務員CD
	ArrayList<String> SearchDriverUserName				= new ArrayList<String>();		//乗務員名
	ArrayList<String> SearchDriverCallName				= new ArrayList<String>();		//乗務員呼称
	ArrayList<Integer> SearchSetBinNo					= new ArrayList<Integer>();		//二次配車便NO
	ArrayList<String> SearchEntryDateStr				= new ArrayList<String>();		//登録日開始
	ArrayList<String> SearchEntryDateEnd				= new ArrayList<String>();		//登録日終了
	ArrayList<String> SearchUpdateDateStr				= new ArrayList<String>();		//更新日開始
	ArrayList<String> SearchUpdateDateEnd				= new ArrayList<String>();		//更新日終了
	ArrayList<String> SearchEntryUser					= new ArrayList<String>();		//登録者
	ArrayList<String> SearchUpdateUser					= new ArrayList<String>();		//更新者
	boolean AllSearch = false;
	
	Object[][] MyDriverListRt = M100_MyDriverListRt.MyDriverListRt(
					 SearchMyDriverListCd
					,SearchMyDriverListName
					,SearchUseWHCD
					,SearchUseWHName
					,SearchUseShippingCompanyCd
					,SearchUseShippingCompanyName
					,SearchUseUserCd
					,SearchUseUserName
					,SearchMyDriverCd
					,SearchDriverWHCD
					,SearchDriverWHName
					,SearchDriverShippingCompanyCd
					,SearchDriverShippingCompanyName
					,SearchDriverUserCd
					,SearchDriverUserName
					,SearchDriverCallName
					,SearchSetBinNo
					,SearchEntryDateStr
					,SearchEntryDateEnd
					,SearchUpdateDateStr
					,SearchUpdateDateEnd
					,SearchEntryUser
					,SearchUpdateUser
					,AllSearch
					);
					
	String GetMyDriverListCd			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColMyDriverListCd];
	String GetMyDriverListName			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColMyDriverListName];
	String GetUseWHCD					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseWHCD];
	String GetUseWHName					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseWHName];
	String GetUseShippingCompanyCd		= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseShippingCompanyCd];
	String GetUseShippingCompanyName	= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseShippingCompanyName];
	String GetUseUserCd					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseUserCd];
	String GetUseUserName				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUseUserName];
	String GetMyDriverCd				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColMyDriverCd];
	String GetDriverWHCD				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverWHCD];
	String GetDriverWHName				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverWHName];
	String GetDriverShippingCompanyCd	= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverShippingCompanyCd];
	String GetDriverShippingCompanyName	= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverShippingCompanyName];
	String GetDriverUserCd				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverUserCd];
	String GetDriverUserName			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverUserName];
	String GetDriverCallName			= (String)MyDriverListRt[i][M100_MyDriverListRt.ColDriverCallName];
	int GetSetBinNo						= (int)MyDriverListRt[i][M100_MyDriverListRt.ColSetBinNo];
	String GetEntryDate					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColEntryDate];
	String GetUpdateDate				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUpdateDate];
	String GetEntryUser					= (String)MyDriverListRt[i][M100_MyDriverListRt.ColEntryUser];
	String GetUpdateUser				= (String)MyDriverListRt[i][M100_MyDriverListRt.ColUpdateUser];
	
	*/
	
	static final int ColMyDriverListCd				=  0;
	static final int ColMyDriverListName				=  1;
	static final int ColMyDriverCd					=  2;
	static final int ColDriverCallName				=  3;
	static final int ColDriverUserCd					=  4;
	static final int ColDriverUserName				=  5;
	static final int ColSetBinNo						=  6;
	static final int ColDriverWHCD					=  7;
	static final int ColDriverWHName					=  8;
	static final int ColDriverShippingCompanyCd		=  9;
	static final int ColDriverShippingCompanyName	= 10;
	static final int ColUseWHCD						= 11;
	static final int ColUseWHName						= 12;
	static final int ColUseShippingCompanyCd			= 13;
	static final int ColUseShippingCompanyName		= 14;
	static final int ColUseUserCd						= 15;
	static final int ColUseUserName					= 16;
	static final int ColEntryDate						= 17;
	static final int ColUpdateDate					= 18;
	static final int ColEntryUser						= 19;
	static final int ColUpdateUser					= 20;
	
	static final int ColSearchMyDriverListCd					=  0;
	static final int ColSearchMyDriverListName				=  1;
	static final int ColSearchUseWHCD							=  2;
	static final int ColSearchUseWHName						=  3;
	static final int ColSearchUseShippingCompanyCd			=  4;
	static final int ColSearchUseShippingCompanyName		=  5;
	static final int ColSearchUseUserCd						=  6;
	static final int ColSearchUseUserName					=  7;
	static final int ColSearchMyDriverCd						=  8;
	static final int ColSearchDriverWHCD						=  9;
	static final int ColSearchDriverWHName					= 10;
	static final int ColSearchDriverShippingCompanyCd		= 11;
	static final int ColSearchDriverShippingCompanyName	= 12;
	static final int ColSearchDriverUserCd					= 13;
	static final int ColSearchDriverUserName					= 14;
	static final int ColSearchDriverCallName					= 15;
	static final int ColSearchSetBinNo						= 16;
	static final int ColSearchEntryDateStr					= 17;
	static final int ColSearchEntryDateEnd					= 18;
	static final int ColSearchUpdateDateStr					= 19;
	static final int ColSearchUpdateDateEnd					= 20;
	static final int ColSearchEntryUser						= 21;
	static final int ColSearchUpdateUser						= 22;
	
	public static Object[][] RtMyDriverListRt(){

		Object[][] Rt	={
				 {"MyDriverListCd"				,ColMyDriverListCd				,"String"		,"乗務員リストCD"			,"Key"	}
				,{"MyDriverListName"			,ColMyDriverListName				,"String"		,"乗務員リスト名"			,""		}
				,{"UseWHCD"						,ColUseWHCD						,"String"		,"利用者所属倉庫CD"			,""		}
				,{"UseWHName"					,ColUseWHName						,"String"		,"利用者所属倉庫名"			,""		}
				,{"UseShippingCompanyCd"		,ColUseShippingCompanyCd			,"String"		,"利用者所属運送会社CD"		,""		}
				,{"UseShippingCompanyName"		,ColUseShippingCompanyName		,"String"		,"利用者所属運送会社名"		,""		}
				,{"UseUserCd"					,ColUseUserCd						,"String"		,"利用者CD"					,""		}
				,{"UseUserName"					,ColUseUserName					,"String"		,"利用者名"					,""		}
				,{"MyDriverCd"					,ColMyDriverCd					,"String"		,"乗務員呼出しCD"			,"Key"	}
				,{"DriverWHCD"					,ColDriverWHCD					,"String"		,"乗務員所属倉庫CD"			,""		}
				,{"DriverWHName"				,ColDriverWHName					,"String"		,"乗務員所属倉庫名"			,""		}
				,{"DriverShippingCompanyCd"		,ColDriverShippingCompanyCd		,"String"		,"乗務員所属運送会社CD"		,""		}
				,{"DriverShippingCompanyName"	,ColDriverShippingCompanyName	,"String"		,"乗務員所属運送会社名"		,""		}
				,{"DriverUserCd"				,ColDriverUserCd					,"String"		,"乗務員CD"					,""		}
				,{"DriverUserName"				,ColDriverUserName				,"String"		,"乗務員名"					,""		}
				,{"DriverCallName"				,ColDriverCallName				,"String"		,"乗務員呼称"				,""		}
				,{"SetBinNo"					,ColSetBinNo						,"int"			,"二次配車便NO"				,""		}
				,{"EntryDate"					,ColEntryDate						,"DateTime"		,"登録日"					,""		}
				,{"UpdateDate"					,ColUpdateDate					,"DateTime"		,"更新日"					,""		}
				,{"EntryUser"					,ColEntryUser						,"String"		,"登録者"					,""		}
				,{"UpdateUser"					,ColUpdateUser					,"String"		,"更新者"					,""		}
				};

		Rt = B100_LanguageControl.RtControl(Rt);

		return Rt;
		
	}
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"			,ColSearchMyDriverListCd					,""													,"乗務員リストCD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchMyDriverListName				,""													,"乗務員リスト名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseWHCD							,B100_DefaultVariable.SearchWhList				,"利用者所属倉庫CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseWHName						,""													,"利用者所属倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseShippingCompanyCd			,B100_DefaultVariable.SearchShippingCompanyList	,"利用者所属運送会社CD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseShippingCompanyName		,""													,"利用者所属運送会社名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchUseUserCd						,""													,"利用者CD"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchUseUserName					,""													,"利用者名"					,""		}
					,{"String"		,null	,"Exact"			,ColSearchMyDriverCd						,""													,"乗務員呼出しCD"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverWHCD						,B100_DefaultVariable.SearchWhList				,"乗務員所属倉庫CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverWHName					,""													,"乗務員所属倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverShippingCompanyCd		,B100_DefaultVariable.SearchShippingCompanyList	,"乗務員所属運送会社CD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverShippingCompanyName	,""													,"乗務員所属運送会社名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverUserCd					,""													,"乗務員CD"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverUserName					,""													,"乗務員名"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverCallName					,""													,"乗務員呼称"				,""		}
					,{"int"			,null	,"Exact"			,ColSearchSetBinNo						,""													,"二次配車便NO"				,""		}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateStr					,""													,"登録日"					,"開始"	}
					,{"DateTime"	,null	,"RangeEnd"			,ColSearchEntryDateEnd					,""													,"登録日"					,"終了"	}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchUpdateDateStr					,""													,"更新日"					,"開始"	}
					,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateEnd					,""													,"更新日"					,"終了"	}
					,{"String"		,null	,"Partial"			,ColSearchEntryUser						,""													,"登録者"					,""		}
					,{"String"		,null	,"Partial"			,ColSearchUpdateUser						,""													,"更新者"					,""		}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	
	public static Object[][] MyDriverListRt(
			 	 ArrayList<String> SearchMyDriverListCd
				,ArrayList<String> SearchMyDriverListName
				,ArrayList<String> SearchUseWHCD
				,ArrayList<String> SearchUseWHName
				,ArrayList<String> SearchUseShippingCompanyCd
				,ArrayList<String> SearchUseShippingCompanyName
				,ArrayList<String> SearchUseUserCd
				,ArrayList<String> SearchUseUserName
				,ArrayList<String> SearchMyDriverCd
				,ArrayList<String> SearchDriverWHCD
				,ArrayList<String> SearchDriverWHName
				,ArrayList<String> SearchDriverShippingCompanyCd
				,ArrayList<String> SearchDriverShippingCompanyName
				,ArrayList<String> SearchDriverUserCd
				,ArrayList<String> SearchDriverUserName
				,ArrayList<String> SearchDriverCallName
				,ArrayList<Integer> SearchSetBinNo
				,ArrayList<String> SearchEntryDateStr
				,ArrayList<String> SearchEntryDateEnd
				,ArrayList<String> SearchUpdateDateStr
				,ArrayList<String> SearchUpdateDateEnd
				,ArrayList<String> SearchEntryUser
				,ArrayList<String> SearchUpdateUser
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
				case ColSearchMyDriverCd:	
					Definition[i][1]	= SearchMyDriverCd;
					break;
				case ColSearchDriverWHCD:	
					Definition[i][1]	= SearchDriverWHCD;
					break;
				case ColSearchDriverWHName:	
					Definition[i][1]	= SearchDriverWHName;
					break;
				case ColSearchDriverShippingCompanyCd:	
					Definition[i][1]	= SearchDriverShippingCompanyCd;
					break;
				case ColSearchDriverShippingCompanyName:	
					Definition[i][1]	= SearchDriverShippingCompanyName;
					break;
				case ColSearchDriverUserCd:	
					Definition[i][1]	= SearchDriverUserCd;
					break;
				case ColSearchDriverUserName:	
					Definition[i][1]	= SearchDriverUserName;
					break;
				case ColSearchDriverCallName:	
					Definition[i][1]	= SearchDriverCallName;
					break;
				case ColSearchSetBinNo:	
					Definition[i][1]	= SearchSetBinNo;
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
					SearchMyDriverListCd					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMyDriverListName:	
					SearchMyDriverListName					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseWHCD:	
					SearchUseWHCD							= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseWHName:	
					SearchUseWHName							= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseShippingCompanyCd:	
					SearchUseShippingCompanyCd				= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseShippingCompanyName:	
					SearchUseShippingCompanyName			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseUserCd:	
					SearchUseUserCd							= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUseUserName:	
					SearchUseUserName						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchMyDriverCd:	
					SearchMyDriverCd						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverWHCD:	
					SearchDriverWHCD						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverWHName:	
					SearchDriverWHName						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverShippingCompanyCd:	
					SearchDriverShippingCompanyCd			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverShippingCompanyName:	
					SearchDriverShippingCompanyName			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverUserCd:	
					SearchDriverUserCd						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverUserName:	
					SearchDriverUserName					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchDriverCallName:	
					SearchDriverCallName					= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchSetBinNo:	
					SearchSetBinNo							= (ArrayList<Integer>)Definition[i][1];
					break;
				case ColSearchEntryDateStr:	
					SearchEntryDateStr						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryDateEnd:	
					SearchEntryDateEnd						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateStr:	
					SearchUpdateDateStr						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateEnd:	
					SearchUpdateDateEnd						= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryUser:	
					SearchEntryUser							= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateUser:	
					SearchUpdateUser						= (ArrayList<String>)Definition[i][1];
					break;
				default:
					break;
			}
		}
		
		Object[][] rt = MyDriverListRtMain(
					 SearchMyDriverListCd
					,SearchMyDriverListName
					,SearchUseWHCD
					,SearchUseWHName
					,SearchUseShippingCompanyCd
					,SearchUseShippingCompanyName
					,SearchUseUserCd
					,SearchUseUserName
					,SearchMyDriverCd
					,SearchDriverWHCD
					,SearchDriverWHName
					,SearchDriverShippingCompanyCd
					,SearchDriverShippingCompanyName
					,SearchDriverUserCd
					,SearchDriverUserName
					,SearchDriverCallName
					,SearchSetBinNo
					,SearchEntryDateStr
					,SearchEntryDateEnd
					,SearchUpdateDateStr
					,SearchUpdateDateEnd
					,SearchEntryUser
					,SearchUpdateUser
					,AllSearch
					);
		return rt;
		
	}
	
	private static Object[][] MyDriverListRtMain(
			 ArrayList<String> SearchMyDriverListCd
			,ArrayList<String> SearchMyDriverListName
			,ArrayList<String> SearchUseWHCD
			,ArrayList<String> SearchUseWHName
			,ArrayList<String> SearchUseShippingCompanyCd
			,ArrayList<String> SearchUseShippingCompanyName
			,ArrayList<String> SearchUseUserCd
			,ArrayList<String> SearchUseUserName
			,ArrayList<String> SearchMyDriverCd
			,ArrayList<String> SearchDriverWHCD	
			,ArrayList<String> SearchDriverWHName
			,ArrayList<String> SearchDriverShippingCompanyCd
			,ArrayList<String> SearchDriverShippingCompanyName
			,ArrayList<String> SearchDriverUserCd
			,ArrayList<String> SearchDriverUserName
			,ArrayList<String> SearchDriverCallName
			,ArrayList<Integer> SearchSetBinNo
			,ArrayList<String> SearchEntryDateStr
			,ArrayList<String> SearchEntryDateEnd
			,ArrayList<String> SearchUpdateDateStr
			,ArrayList<String> SearchUpdateDateEnd
			,ArrayList<String> SearchEntryUser
			,ArrayList<String> SearchUpdateUser
			,boolean AllSearch
			){
		
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		Object[][] rt = new Object[0][RtMyDriverListRt().length];
		
		String sql = "select "
				+"(KM0126_MyDriverList.MyDriverListCd) 				as MyDriverListCd,\n"					//乗務員リストコード
				+"(KM0125_MyDriverMST.MyDriverListName) 			as MyDriverListName,\n"					//乗務員リスト名
				+"(KM0125_MyDriverMST.UseWHCD) 						as UseWHCD,\n"							//利用者所属倉庫コード
				+"(BossWh.WHName) 									as UseWHName,\n"						//利用者所属倉庫名
				+"(KM0125_MyDriverMST.UseShippingCompanyCd)			as UseShippingCompanyCd,\n"				//利用者所属運送会社CD
				+"(BossSpc.ShippingCompanyName01) 					as UseShippingCompanyName,\n"			//利用者所属運送会社名
				+"(KM0125_MyDriverMST.UseUserCd) 					as UseUserCd,\n"						//利用者CD
				+"(BossUser.UserName01) 							as UseUserName,\n"						//利用者名
				+"(KM0126_MyDriverList.MyDriverCd) 					as MyDriverCd,\n"						//乗務員呼出しコード
				+"(KM0126_MyDriverList.DriverWHCD) 					as DriverWHCD,\n"						//乗務員所属倉庫コード
				+"(DriverWh.WHName) 								as DriverWHName,\n"						//乗務員所属倉庫名
				+"(KM0126_MyDriverList.DriverShippingCompanyCd) 	as DriverShippingCompanyCd,\n"			//乗務員所属運送会社CD
				+"(DriverSpc.ShippingCompanyName01) 				as DriverShippingCompanyName,\n"		//乗務員所属運送会社名
				+"(KM0126_MyDriverList.DriverUserCd) 				as DriverUserCd,\n"						//乗務員CD
				+"(DriverUser.UserName01) 							as DriverUserName,\n"					//乗務員名
				+"(KM0126_MyDriverList.DriverCallName) 				as DriverCallName,\n"					//乗務員呼称
				+"(KM0126_MyDriverList.SetBinNo) 					as SetBinNo,\n"							//二次配車便NO
				+"(KM0126_MyDriverList.EntryDate) 					as EntryDate,\n"						//登録日
				+"(KM0126_MyDriverList.UpdateDate) 					as UpdateDate,\n"						//更新日
				+"(KM0126_MyDriverList.EntryUser) 					as EntryUser,\n"						//登録者
				+"(KM0126_MyDriverList.UpdateUser) 					as UpdateUser \n"						//更新者
				
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0126_MyDriverList \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0125_MyDriverMST "
				+ " on(KM0126_MyDriverList.MyDriverListCd=KM0125_MyDriverMST.MyDriverListCd)\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST BossWh"
				+ " on(KM0125_MyDriverMST.UseWHCD = "+"BossWh.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST BossSpc"
				+ " on(KM0125_MyDriverMST.UseShippingCompanyCd = BossSpc.ShippingCompanyCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST BossUser"
				+ " on(KM0125_MyDriverMST.UseWHCD = BossUser.WHCD"
				+ " and KM0125_MyDriverMST.UseShippingCompanyCd = BossUser.ShippingCompanyCd"
				+ " and KM0125_MyDriverMST.UseUserCd = BossUser.UserCd)\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST DriverWh"
				+ " on(KM0126_MyDriverList.DriverWHCD = "+"DriverWh.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST DriverSpc"
				+ " on(KM0126_MyDriverList.DriverShippingCompanyCd = DriverSpc.ShippingCompanyCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST DriverUser"
				+ " on(KM0126_MyDriverList.DriverWHCD = DriverUser.WHCD"
				+ " and KM0126_MyDriverList.DriverShippingCompanyCd = DriverUser.ShippingCompanyCd"
				+ " and KM0126_MyDriverList.DriverUserCd = DriverUser.UserCd)\n"
				
				+ " where 1=1 \n";
		
		if(null !=SearchMyDriverListCd && SearchMyDriverListCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchMyDriverListCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.MyDriverListCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchMyDriverListName && SearchMyDriverListName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchMyDriverListName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.MyDriverListName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseWHCD && SearchUseWHCD.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseWHCD.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseWHCD =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseWHName && SearchUseWHName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseWHName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " BossWh.WHName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseShippingCompanyCd && SearchUseShippingCompanyCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseShippingCompanyCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseShippingCompanyCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseShippingCompanyName && SearchUseShippingCompanyName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseShippingCompanyName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " BossSpc.ShippingCompanyName01 like ?";
				sql = sql + " or BossSpc.ShippingCompanyName02 like ?";
				sql = sql + " or BossSpc.ShippingCompanyName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseUserCd && SearchUseUserCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseUserCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0125_MyDriverMST.UseUserCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUseUserName && SearchUseUserName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUseUserName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " BossUser.UserName01 like ?";
				sql = sql + " or BossUser.UserName02 like ?";
				sql = sql + " or BossUser.UserName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchMyDriverCd && SearchMyDriverCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchMyDriverCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.MyDriverCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverWHCD && SearchDriverWHCD.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWHCD.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.DriverWHCD =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverWHName && SearchDriverWHName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWHName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " DriverWh.WHName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverShippingCompanyCd && SearchDriverShippingCompanyCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverShippingCompanyCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.DriverShippingCompanyCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverShippingCompanyName && SearchDriverShippingCompanyName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverShippingCompanyName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " DriverSpc.ShippingCompanyName01 like ?";
				sql = sql + " or DriverSpc.ShippingCompanyName02 like ?";
				sql = sql + " or DriverSpc.ShippingCompanyName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverUserCd && SearchDriverUserCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverUserCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.DriverUserCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverUserName && SearchDriverUserName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverUserName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " DriverUser.UserName01 like ?";
				sql = sql + " or DriverUser.UserName02 like ?";
				sql = sql + " or DriverUser.UserName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverCallName && SearchDriverCallName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCallName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.DriverCallName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchSetBinNo && SearchSetBinNo.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchSetBinNo.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.SetBinNo = ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.EntryDate >= ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.EntryDate <= ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.UpdateDate >=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.UpdateDate <=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchEntryUser && SearchEntryUser.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryUser.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.EntryUser like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUpdateUser && SearchUpdateUser.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateUser.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0126_MyDriverList.UpdateUser lile ?";
			}
			sql = sql +")\n";
		}
		
		sql = sql + " order by KM0125_MyDriverMST.UseWHCD,KM0125_MyDriverMST.UseShippingCompanyCd,KM0125_MyDriverMST.UseUserCd,KM0126_MyDriverList.MyDriverListCd,KM0126_MyDriverList.MyDriverCd";
		//System.out.println(sql);
		if(SearchKick) {
			A100_DbConnect.DB_CONN("NYANKO");
			
			ResultSet rset01 = null;
			PreparedStatement stmt01 = null;
			try {
				stmt01 = A100_DbConnect.conn.prepareStatement(sql);
				int StmtCount = 0;
				
				if(null !=SearchMyDriverListCd && SearchMyDriverListCd.size()>0) {
					for(int i=0;i<SearchMyDriverListCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchMyDriverListCd.get(i)+"");
					}
				}
				if(null !=SearchMyDriverListName && SearchMyDriverListName.size()>0) {
					for(int i=0;i<SearchMyDriverListName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchMyDriverListName.get(i)+"%");
					}
				}
				if(null !=SearchUseWHCD && SearchUseWHCD.size()>0) {
					for(int i=0;i<SearchUseWHCD.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseWHCD.get(i)+"");
					}
				}
				if(null !=SearchUseWHName && SearchUseWHName.size()>0) {
					for(int i=0;i<SearchUseWHName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseWHName.get(i)+"%");
					}
				}
				if(null !=SearchUseShippingCompanyCd && SearchUseShippingCompanyCd.size()>0) {
					for(int i=0;i<SearchUseShippingCompanyCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseShippingCompanyCd.get(i)+"");
					}
				}
				if(null !=SearchUseShippingCompanyName && SearchUseShippingCompanyName.size()>0) {
					for(int i=0;i<SearchUseShippingCompanyName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseShippingCompanyName.get(i)+"%");
					}
				}
				if(null !=SearchUseUserCd && SearchUseUserCd.size()>0) {
					for(int i=0;i<SearchUseUserCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUseUserCd.get(i)+"");
					}
				}
				if(null !=SearchUseUserName && SearchUseUserName.size()>0) {
					for(int i=0;i<SearchUseUserName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUseUserName.get(i)+"%");
					}
				}
				if(null !=SearchMyDriverCd && SearchMyDriverCd.size()>0) {
					for(int i=0;i<SearchMyDriverCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchMyDriverCd.get(i)+"");
					}
				}
				if(null !=SearchDriverWHCD && SearchDriverWHCD.size()>0) {
					for(int i=0;i<SearchDriverWHCD.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverWHCD.get(i)+"");
					}
				}
				if(null !=SearchDriverWHName && SearchDriverWHName.size()>0) {
					for(int i=0;i<SearchDriverWHName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverWHName.get(i)+"%");
					}
				}
				if(null !=SearchDriverShippingCompanyCd && SearchDriverShippingCompanyCd.size()>0) {
					for(int i=0;i<SearchDriverShippingCompanyCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverShippingCompanyCd.get(i)+"");
					}
				}
				if(null !=SearchDriverShippingCompanyName && SearchDriverShippingCompanyName.size()>0) {
					for(int i=0;i<SearchDriverShippingCompanyName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverShippingCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverShippingCompanyName.get(i)+"%");
					}
				}
				if(null !=SearchDriverUserCd && SearchDriverUserCd.size()>0) {
					for(int i=0;i<SearchDriverUserCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverUserCd.get(i)+"");
					}
				}
				if(null !=SearchDriverUserName && SearchDriverUserName.size()>0) {
					for(int i=0;i<SearchDriverUserName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverUserName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverUserName.get(i)+"%");
					}
				}
				if(null !=SearchDriverCallName && SearchDriverCallName.size()>0) {
					for(int i=0;i<SearchDriverCallName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCallName.get(i)+"%");
					}
				}
				if(null !=SearchSetBinNo && SearchSetBinNo.size()>0) {
					for(int i=0;i<SearchSetBinNo.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchSetBinNo.get(i)+"");
					}
				}
				if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
					for(int i=0;i<SearchEntryDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateStr.get(i)+"");
					}
				}
				if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
					for(int i=0;i<SearchEntryDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchEntryDateEnd.get(i)+"");
					}
				}
				if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
					for(int i=0;i<SearchUpdateDateStr.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateStr.get(i)+"");
					}
				}
				if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
					for(int i=0;i<SearchUpdateDateEnd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchUpdateDateEnd.get(i)+"");
					}
				}
				if(null !=SearchEntryUser && SearchEntryUser.size()>0) {
					for(int i=0;i<SearchEntryUser.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchEntryUser.get(i)+"%");
					}
				}
				if(null !=SearchUpdateUser && SearchUpdateUser.size()>0) {
					for(int i=0;i<SearchUpdateUser.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchUpdateUser.get(i)+"%");
					}
				}
				rset01 = stmt01.executeQuery();
				
				rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtMyDriverListRt());
				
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
}