import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class M100_CourseDeliveryMSTRt{
	/*
	コピペ用
	ArrayList<String> SearchWhCd				= new ArrayList<String>();
	ArrayList<String> SearchWHName				= new ArrayList<String>();
	ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();
	ArrayList<String> SearchCourseGpName		= new ArrayList<String>();
	ArrayList<String> SearchCourseCd			= new ArrayList<String>();
	ArrayList<String> SearchCourseName			= new ArrayList<String>();
	ArrayList<String> SearchDeliCd				= new ArrayList<String>();
	ArrayList<String> SearchDeliName			= new ArrayList<String>();
	ArrayList<Integer> SearchCourseOrderMin		= new ArrayList<Integer>();
	ArrayList<Integer> SearchCourseOrderMax		= new ArrayList<Integer>();
	ArrayList<String> SearchDriverWhCd			= new ArrayList<String>();
	ArrayList<String> SearchDriverWhName		= new ArrayList<String>();
	ArrayList<String> SearchDriverCompanyCd		= new ArrayList<String>();
	ArrayList<String> SearchDriverCompanyName	= new ArrayList<String>();
	ArrayList<String> SearchDriverCd			= new ArrayList<String>();
	ArrayList<String> SearchDriverName			= new ArrayList<String>();
	ArrayList<Integer> SearchSetBinNo			= new ArrayList<Integer>();
	ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();
	ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();
	ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();
	ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();
	boolean AllSearch	 = false;
	
	Object[][] CourseDeliveryMSTRt	= M100_CourseDeliveryMSTRt.CourseDeliveryMSTRt(
								SearchWhCd
								,SearchWHName
								,SearchCourseGpCd
								,SearchCourseGpName
								,SearchCourseCd
								,SearchCourseName
								,SearchDeliCd
								,SearchDeliName
								,SearchCourseOrderMin
								,SearchCourseOrderMax
								,SearchDriverWhCd
								,SearchDriverWhName
								,SearchDriverCompanyCd
								,SearchDriverCompanyName
								,SearchDriverCd
								,SearchDriverName
								,SearchSetBinNo
								,SearchEntryDateStr
								,SearchEntryDateEnd
								,SearchUpdateDateStr
								,SearchUpdateDateEnd
								,AllSearch
								);
								
	String GetWhCd					= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColWhCd];					//出発倉庫コード
	String GetWHName				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColWHName];				//出荷倉庫名
	String GetCourseGpCd			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseGpCd];			//コースグループCD
	String GetCourseGpName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseGpName];			//コースグループ名
	String GetCourseCd				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseCd];				//コースCd
	String GetCourseName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseName];			//コース名
	String GetDeliCd				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliCd];				//届先Cd
	String GetDeliName				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliName];				//届先名
	String GetDriverWhCd			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverWhCd];			//乗務員所属倉庫CD
	String GetDriverWhName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverWhName];			//乗務員倉庫倉庫名
	String GetDriverCompanyCd		= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverCompanyCd];		//運送会社CD
	String GetDriverCompanyName		= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverCompanyName];	//運送会社名
	String GetDriverCd				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverCd];				//乗務員CD
	String GetDriverName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDriverName];			//乗務員名
	int GetSetBinNo					= (int)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColSetBinNo];				//二次配車便NO
	int GetOnePitOneDeliveryFg		= (int)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColOnePitOneDeliveryFg];		//ピット割付フラグ
	String GetEntryDate				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColEntryDate];			//登録日
	String GetUpdateDate			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColUpdateDate];			//更新日
	String GetEntryUser				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColEntryUser];			//登録者
	String GetUpdateUser			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColUpdateUser];			//更新者
	int GetCourseOrder				= (int)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseOrder];				//コース配送順序
	String GetDeliAdd01				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliAdd01];			//届先住所01
	String GetDeliAdd02				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliAdd02];			//届先住所02
	String GetDeliAdd03				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliAdd03];			//届先住所03
	
	
	*/
	
	static final int ColWhCd							=  0;
	static final int ColWHName							=  1;
	static final int ColCourseGpCd					=  2;
	static final int ColCourseGpName					=  3;
	static final int ColCourseCd						=  4;
	static final int ColCourseName					=  5;
	static final int ColDeliCd							=  6;
	static final int ColDeliName						=  7;
	static final int ColDriverWhCd					=  8;
	static final int ColDriverWhName					=  9;
	static final int ColDriverCompanyCd				= 10;
	static final int ColDriverCompanyName			= 11;
	static final int ColDriverCd						= 12;
	static final int ColDriverName					= 13;
	static final int ColSetBinNo						= 14;
	static final int ColOnePitOneDeliveryFg			= 15;
	static final int ColEntryDate						= 16;
	static final int ColUpdateDate					= 17;
	static final int ColEntryUser						= 18;
	static final int ColUpdateUser					= 19;
	static final int ColCourseOrder					= 20;
	static final int ColDeliAdd01						= 21;
	static final int ColDeliAdd02						= 22;
	static final int ColDeliAdd03						= 23;
	
	static final int ColSearchWhCd					=  0;
	static final int ColSearchWHName					=  1;
	static final int ColSearchCourseGpCd				=  2;
	static final int ColSearchCourseGpName			=  3;
	static final int ColSearchCourseCd				=  4;
	static final int ColSearchCourseName				=  5;
	static final int ColSearchDeliCd					=  6;
	static final int ColSearchDeliName				=  7;
	static final int ColSearchCourseOrderMin			=  8;
	static final int ColSearchCourseOrderMax			=  9;
	static final int ColSearchDriverWhCd				= 10;
	static final int ColSearchDriverWhName			= 11;
	static final int ColSearchDriverCompanyCd		= 12;
	static final int ColSearchDriverCompanyName		= 13;
	static final int ColSearchDriverCd				= 14;
	static final int ColSearchDriverName				= 15;
	static final int ColSearchSetBinNo				= 16;
	static final int ColSearchEntryDateStr			= 17;
	static final int ColSearchEntryDateEnd			= 18;
	static final int ColSearchUpdateDateStr			= 19;
	static final int ColSearchUpdateDateEnd			= 20;
	
	public static Object[][] RtCourseDeliveryMSTRt(){
		Object[][] RtCourseDeliveryMSTRt	={
						 {"WhCd"					,ColWhCd					,"String"		,"出発倉庫コード"		,"Key"	}
						,{"WHName"					,ColWHName					,"String"		,"出荷倉庫名"			,""		}
						,{"CourseGpCd"				,ColCourseGpCd			,"String"		,"コースグループCD"		,"Key"	}
						,{"CourseGpName"			,ColCourseGpName			,"String"		,"コースグループ名"		,""		}
						,{"CourseCd"				,ColCourseCd				,"String"		,"コースCd"				,""		}
						,{"CourseName"				,ColCourseName			,"String"		,"コース名"				,""		}
						,{"DeliCd"					,ColDeliCd					,"String"		,"届先Cd"				,"Key"	}
						,{"DeliName"				,ColDeliName				,"String"		,"届先名"				,""		}
						,{"DriverWhCd"				,ColDriverWhCd			,"String"		,"乗務員所属倉庫CD"		,""		}
						,{"DriverWhName"			,ColDriverWhName			,"String"		,"乗務員倉庫倉庫名"		,""		}
						,{"DriverCompanyCd"			,ColDriverCompanyCd		,"String"		,"運送会社CD"			,""		}
						,{"DriverCompanyName"		,ColDriverCompanyName	,"String"		,"運送会社名"			,""		}
						,{"DriverCd"				,ColDriverCd				,"String"		,"乗務員CD"				,""		}
						,{"DriverName"				,ColDriverName			,"String"		,"乗務員名"				,""		}
						,{"SetBinNo"				,ColSetBinNo				,"int"			,"二次配車便NO"			,""		}
						,{"OnePitOneDeliveryFg"		,ColOnePitOneDeliveryFg	,"int"			,"ピット割付フラグ"		,""		}
						,{"EntryDate"				,ColEntryDate				,"DateTime"		,"登録日"				,""		}
						,{"UpdateDate"				,ColUpdateDate			,"DateTime"		,"更新日"				,""		}
						,{"EntryUser"				,ColEntryUser				,"String"		,"登録者"				,""		}
						,{"UpdateUser"				,ColUpdateUser			,"String"		,"更新者"				,""		}
						,{"CourseOrder"				,ColCourseOrder			,"int"			,"コース配送順序"		,""		}
						,{"DeliAdd01"				,ColDeliAdd01				,"String"		,"届先住所01"			,""		}
						,{"DeliAdd02"				,ColDeliAdd02				,"String"		,"届先住所02"			,""		}
						,{"DeliAdd03"				,ColDeliAdd03				,"String"		,"届先住所03"			,""		}
						};
		
		RtCourseDeliveryMSTRt = B100_LanguageControl.RtControl(RtCourseDeliveryMSTRt);
		
		return RtCourseDeliveryMSTRt;
	}
	
	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"			,ColSearchWhCd					,B100_DefaultVariable.SearchWhList				,"出荷倉庫CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchWHName					,""													,"出荷倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchCourseGpCd				,""													,"コースグループCD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchCourseGpName			,""													,"コースグループ名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchCourseCd				,""													,"コースCd"				,""		}
					,{"String"		,null	,"Partial"			,ColSearchCourseName				,""													,"コース名"				,""		}
					,{"String"		,null	,"Exact"			,ColSearchDeliCd					,""													,"届先Cd"				,""		}
					,{"String"		,null	,"Partial"			,ColSearchDeliName				,""													,"届先名"				,""		}
					,{"int"			,null	,"RangeMin"			,ColSearchCourseOrderMin			,""													,"コース配送順序"		,"最小"	}
					,{"int"			,null	,"RangeMax"			,ColSearchCourseOrderMax			,""													,"コース配送順序"		,"最大"	}
					,{"String"		,null	,"Exact"			,ColSearchDriverWhCd				,B100_DefaultVariable.SearchWhList				,"乗務員所属倉庫CD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverWhName			,""													,"乗務員倉庫倉庫名"		,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverCompanyCd		,B100_DefaultVariable.SearchShippingCompanyList	,"運送会社CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchDriverCompanyName		,""													,"運送会社名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverCd				,""													,"乗務員CD"				,""		}
					,{"String"		,null	,"Exact"			,ColSearchDriverName				,""													,"乗務員名"				,""		}
					,{"int"			,null	,"Exact"			,ColSearchSetBinNo				,""													,"二次配車便NO"			,""		}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateStr			,""													,"登録日"				,"開始"	}
					,{"DateTime"	,null	,"RangeEnd"			,ColSearchEntryDateEnd			,""													,"登録日"				,"終了"	}
				 	,{"DateTime"	,null	,"RangeStr"			,ColSearchUpdateDateStr			,""													,"更新日"				,"開始"	}
				 	,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateEnd			,""													,"更新日"				,"終了"	}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	public static Object[][] CourseDeliveryMSTRt(
			 ArrayList<String> SearchWhCd
			,ArrayList<String> SearchWHName
			,ArrayList<String> SearchCourseGpCd
			,ArrayList<String> SearchCourseGpName
			,ArrayList<String> SearchCourseCd
			,ArrayList<String> SearchCourseName
			,ArrayList<String> SearchDeliCd
			,ArrayList<String> SearchDeliName
			,ArrayList<Integer> SearchCourseOrderMin
			,ArrayList<Integer> SearchCourseOrderMax
			,ArrayList<String> SearchDriverWhCd
			,ArrayList<String> SearchDriverWhName
			,ArrayList<String> SearchDriverCompanyCd
			,ArrayList<String> SearchDriverCompanyName
			,ArrayList<String> SearchDriverCd
			,ArrayList<String> SearchDriverName
			,ArrayList<Integer> SearchSetBinNo
			,ArrayList<String> SearchEntryDateStr
			,ArrayList<String> SearchEntryDateEnd
			,ArrayList<String> SearchUpdateDateStr
			,ArrayList<String> SearchUpdateDateEnd
			,boolean AllSearch
			){
		
		Object[][] Definition = DefinitionRt();
		
		for(int i=0;i<Definition.length;i++) {
			switch((int)Definition[i][3]) {
					case ColSearchWhCd:
						Definition[i][1]	= SearchWhCd;
						break;
					case ColSearchWHName:	
						Definition[i][1]	= SearchWHName;
						break;
					case ColSearchCourseGpCd:	
						Definition[i][1]	= SearchCourseGpCd;
						break;
					case ColSearchCourseGpName:	
						Definition[i][1]	= SearchCourseGpName;
						break;
					case ColSearchCourseCd:	
						Definition[i][1]	= SearchCourseCd;
						break;
					case ColSearchCourseName:	
						Definition[i][1]	= SearchCourseName;
						break;
					case ColSearchDeliCd:	
						Definition[i][1]	= SearchDeliCd;
						break;
					case ColSearchDeliName:	
						Definition[i][1]	= SearchDeliName;
						break;
					case ColSearchCourseOrderMin:	
						Definition[i][1]	= SearchCourseOrderMin;
						break;
					case ColSearchCourseOrderMax:	
						Definition[i][1]	= SearchCourseOrderMax;
						break;
					case ColSearchDriverWhCd:	
						Definition[i][1]	= SearchDriverWhCd;
						break;
					case ColSearchDriverWhName:	
						Definition[i][1]	= SearchDriverWhName;
						break;
					case ColSearchDriverCompanyCd:	
						Definition[i][1]	= SearchDriverCompanyCd;
						break;
					case ColSearchDriverCompanyName:	
						Definition[i][1]	= SearchDriverCompanyName;
						break;
					case ColSearchDriverCd:	
						Definition[i][1]	= SearchDriverCd;
						break;
					case ColSearchDriverName:	
						Definition[i][1]	= SearchDriverName;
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
					case ColSearchWhCd:
						SearchWhCd				= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchWHName:	
						SearchWHName			= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchCourseGpCd:	
						SearchCourseGpCd		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchCourseGpName:	
						SearchCourseGpName		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchCourseCd:	
						SearchCourseCd			= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchCourseName:	
						SearchCourseName		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDeliCd:	
						SearchDeliCd			= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDeliName:	
						SearchDeliName			= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchCourseOrderMin:	
						SearchCourseOrderMin	= (ArrayList<Integer>)Definition[i][1];
						break;
					case ColSearchCourseOrderMax:	
						SearchCourseOrderMax	= (ArrayList<Integer>)Definition[i][1];
						break;
					case ColSearchDriverWhCd:	
						SearchDriverWhCd		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDriverWhName:	
						SearchDriverWhName		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDriverCompanyCd:	
						SearchDriverCompanyCd	= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDriverCompanyName:	
						SearchDriverCompanyName	= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDriverCd:	
						SearchDriverCd			= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchDriverName:	
						SearchDriverName		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchSetBinNo:	
						SearchSetBinNo			= (ArrayList<Integer>)Definition[i][1];
						break;
					case ColSearchEntryDateStr:	
						SearchEntryDateStr		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchEntryDateEnd:	
						SearchEntryDateEnd		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchUpdateDateStr:	
						SearchUpdateDateStr		= (ArrayList<String>)Definition[i][1];
						break;
					case ColSearchUpdateDateEnd:	
						SearchUpdateDateEnd		= (ArrayList<String>)Definition[i][1];
						break;
					default:
						break;
			}
		}
		
		Object[][] rt = CourseDeliveryMSTRtMain(
					 SearchWhCd
					,SearchWHName
					,SearchCourseGpCd
					,SearchCourseGpName
					,SearchCourseCd
					,SearchCourseName
					,SearchDeliCd
					,SearchDeliName
					,SearchCourseOrderMin
					,SearchCourseOrderMax
					,SearchDriverWhCd
					,SearchDriverWhName
					,SearchDriverCompanyCd
					,SearchDriverCompanyName
					,SearchDriverCd
					,SearchDriverName
					,SearchSetBinNo
					,SearchEntryDateStr
					,SearchEntryDateEnd
					,SearchUpdateDateStr
					,SearchUpdateDateEnd
					,AllSearch
					);
		return rt;
	}
	
	public static Object[][] CourseDeliveryMSTRtMain(
			 ArrayList<String> SearchWhCd
			,ArrayList<String> SearchWHName
			,ArrayList<String> SearchCourseGpCd
			,ArrayList<String> SearchCourseGpName
			,ArrayList<String> SearchCourseCd
			,ArrayList<String> SearchCourseName
			,ArrayList<String> SearchDeliCd
			,ArrayList<String> SearchDeliName
			,ArrayList<Integer> SearchCourseOrderMin
			,ArrayList<Integer> SearchCourseOrderMax
			,ArrayList<String> SearchDriverWhCd
			,ArrayList<String> SearchDriverWhName
			,ArrayList<String> SearchDriverCompanyCd
			,ArrayList<String> SearchDriverCompanyName
			,ArrayList<String> SearchDriverCd
			,ArrayList<String> SearchDriverName
			,ArrayList<Integer> SearchSetBinNo
			,ArrayList<String> SearchEntryDateStr
			,ArrayList<String> SearchEntryDateEnd
			,ArrayList<String> SearchUpdateDateStr
			,ArrayList<String> SearchUpdateDateEnd
			,boolean AllSearch
			){
		
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		
		Object[][] rt = new Object[0][RtCourseDeliveryMSTRt().length];
		String sql	= "select "
				+"(KM0124_CourseDeliveryMST.WhCd) as WhCd,\n"
				+"max(WH.WHName) as WHName,\n"
				+"(KM0124_CourseDeliveryMST.CourseGpCd) as CourseGpCd,\n"
				+"max(KM0122_CourseGlpMST.CourseGpName) as CourseGpName,\n"
				+"(KM0124_CourseDeliveryMST.CourseCd) as CourseCd,\n"
				+"max(KM0123_CourseMST.CourseName) as CourseName,\n"
				+"(KM0124_CourseDeliveryMST.DeliCd) as DeliCd,\n"
				
				+"max(KM0040_DELIVERYMST.DEName01) as DeliName,\n"
				+"max(KM0040_DELIVERYMST.Add01) as DeliAdd01,\n"
				+"max(KM0040_DELIVERYMST.Add02) as DeliAdd02,\n"
				+"max(KM0040_DELIVERYMST.Add03) as DeliAdd03,\n"
				
				+"max(KM0124_CourseDeliveryMST.EntryDate) as EntryDate,\n"
				+"max(KM0124_CourseDeliveryMST.UpdateDate) as UpdateDate,\n"
				+"max(KM0124_CourseDeliveryMST.EntryUser) as EntryUser,\n"
				+"max(KM0124_CourseDeliveryMST.UpdateUser) as UpdateUser,\n"
				+"(KM0124_CourseDeliveryMST.CourseOrder) as CourseOrder, \n"
				
				+"max(KM0123_CourseMST.DriverWhCd) as DriverWhCd,\n"
				+"max(DWH.WHName) as DriverWhName,\n"
				+"max(KM0123_CourseMST.DriverCompanyCd) as DriverCompanyCd,\n"
				+"max(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01) as DriverCompanyName,\n"
				+"max(KM0123_CourseMST.DriverCd) as DriverCd,\n"
				+"max(KM0020_USERMST.UserName01) as DriverName,\n"
				+"max(KM0123_CourseMST.SetBinNo) as SetBinNo,\n"
				+"max(KM0123_CourseMST.OnePitOneDeliveryFg) as OnePitOneDeliveryFg \n"
				
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0124_CourseDeliveryMST \n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as WH"
				+ " on(KM0124_CourseDeliveryMST.WhCd = "+"WH.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0122_CourseGlpMST"
				+ " on(KM0124_CourseDeliveryMST.WhCd = KM0122_CourseGlpMST.WhCd"
				+ " and KM0124_CourseDeliveryMST.CourseGpCd = KM0122_CourseGlpMST.CourseGpCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0123_CourseMST \n"
				+ " on(KM0124_CourseDeliveryMST.WhCd = KM0123_CourseMST.WhCd"
				+ " and KM0124_CourseDeliveryMST.CourseGpCd = KM0123_CourseMST.CourseGpCd"
				+ " and KM0124_CourseDeliveryMST.CourseCd = KM0123_CourseMST.CourseCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as DWH"
				+ " on(KM0123_CourseMST.WhCd = "+"DWH.WHCD)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0070_SHIPPINGCOMPANYMST"
				+ " on(KM0123_CourseMST.DriverCompanyCd = KM0070_SHIPPINGCOMPANYMST.ShippingCompanyCd)\n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0020_USERMST"
				+ " on(KM0123_CourseMST.DriverWhCd = KM0020_USERMST.WHCD"
				
				+ " and KM0123_CourseMST.DriverCompanyCd = KM0020_USERMST.ShippingCompanyCd"
				+ " and KM0123_CourseMST.DriverCd = KM0020_USERMST.UserCd)\n"
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0040_DELIVERYMST"
				+ " on(KM0124_CourseDeliveryMST.DeliCd=KM0040_DELIVERYMST.DECD)\n"
				+ " where 1=1 \n";
		
		if(null !=SearchWhCd && SearchWhCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchWhCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.WhCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchWHName && SearchWHName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchWHName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " WH.WHName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseGpCd && SearchCourseGpCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseGpCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.CourseGpCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseGpName && SearchCourseGpName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseGpName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.CourseGpName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseCd && SearchCourseCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.CourseCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseName && SearchCourseName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.CourseName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDeliCd && SearchDeliCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDeliCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.DeliCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDeliName && SearchDeliName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDeliName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0040_DELIVERYMST.DEName01 like ?";
				sql = sql + " or KM0040_DELIVERYMST.DEName02 like ?";
				sql = sql + " or KM0040_DELIVERYMST.DEName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseOrderMin && SearchCourseOrderMin.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseOrderMin.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.CourseOrder >=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchCourseOrderMax && SearchCourseOrderMax.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchCourseOrderMax.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.CourseOrder <=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverWhCd && SearchDriverWhCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWhCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverWhCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverWhName && SearchDriverWhName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverWhName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " DWH.WHName like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverCompanyCd && SearchDriverCompanyCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCompanyCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverCompanyCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverCompanyName && SearchDriverCompanyName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCompanyName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName02 like ?";
				sql = sql + " or KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverCd && SearchDriverCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.DriverCd =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchDriverName && SearchDriverName.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchDriverName.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0020_USERMST.UserName01 like ?";
				sql = sql + " or KM0020_USERMST.UserName02 like ?";
				sql = sql + " or KM0020_USERMST.UserName03 like ?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchSetBinNo && SearchSetBinNo.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchSetBinNo.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0123_CourseMST.SetBinNo =?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.EntryDate >=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.EntryDate <=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.UpdateDate >=?";
			}
			sql = sql +")\n";
		}
		if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0124_CourseDeliveryMST.UpdateDate <=?";
			}
			sql = sql +")\n";
		}
		
		sql = sql+"group by KM0124_CourseDeliveryMST.WhCd,KM0124_CourseDeliveryMST.CourseGpCd,KM0124_CourseDeliveryMST.CourseCd,KM0124_CourseDeliveryMST.CourseOrder,KM0124_CourseDeliveryMST.DeliCd \n";
		sql = sql+"order by KM0124_CourseDeliveryMST.WhCd,KM0124_CourseDeliveryMST.CourseGpCd,KM0124_CourseDeliveryMST.CourseCd,KM0124_CourseDeliveryMST.CourseOrder,KM0124_CourseDeliveryMST.DeliCd \n";
		
		//System.out.println(sql);
		if(SearchKick) {
			A100_DbConnect.DB_CONN("NYANKO");
			
			ResultSet rset01 = null;
			PreparedStatement stmt01 = null;
			try {
				stmt01 = A100_DbConnect.conn.prepareStatement(sql);
				int StmtCount = 0;

				if(null !=SearchWhCd && SearchWhCd.size()>0) {
					for(int i=0;i<SearchWhCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchWhCd.get(i)+"");
					}
				}
				if(null !=SearchWHName && SearchWHName.size()>0) {
					for(int i=0;i<SearchWHName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchWHName.get(i)+"%");
					}
				}
				if(null !=SearchCourseGpCd && SearchCourseGpCd.size()>0) {
					for(int i=0;i<SearchCourseGpCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseGpCd.get(i)+"");
					}
				}
				if(null !=SearchCourseGpName && SearchCourseGpName.size()>0) {
					for(int i=0;i<SearchCourseGpName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchCourseGpName.get(i)+"%");
					}
				}
				if(null !=SearchCourseCd && SearchCourseCd.size()>0) {
					for(int i=0;i<SearchCourseCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseCd.get(i)+"");
					}
				}
				if(null !=SearchCourseName && SearchCourseName.size()>0) {
					for(int i=0;i<SearchCourseName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchCourseName.get(i)+"%");
					}
				}
				if(null !=SearchDeliCd && SearchDeliCd.size()>0) {
					for(int i=0;i<SearchDeliCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDeliCd.get(i)+"");
					}
				}
				if(null !=SearchDeliName && SearchDeliName.size()>0) {
					for(int i=0;i<SearchDeliName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDeliName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDeliName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDeliName.get(i)+"%");
					}
				}
				if(null !=SearchCourseOrderMin && SearchCourseOrderMin.size()>0) {
					for(int i=0;i<SearchCourseOrderMin.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseOrderMin.get(i)+"");
					}
				}
				if(null !=SearchCourseOrderMax && SearchCourseOrderMax.size()>0) {
					for(int i=0;i<SearchCourseOrderMax.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchCourseOrderMax.get(i)+"");
					}
				}
				if(null !=SearchDriverWhCd && SearchDriverWhCd.size()>0) {
					for(int i=0;i<SearchDriverWhCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverWhCd.get(i)+"");
					}
				}
				if(null !=SearchDriverWhName && SearchDriverWhName.size()>0) {
					for(int i=0;i<SearchDriverWhName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverWhName.get(i)+"%");
					}
				}
				if(null !=SearchDriverCompanyCd && SearchDriverCompanyCd.size()>0) {
					for(int i=0;i<SearchDriverCompanyCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverCompanyCd.get(i)+"");
					}
				}
				if(null !=SearchDriverCompanyName && SearchDriverCompanyName.size()>0) {
					for(int i=0;i<SearchDriverCompanyName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverCompanyName.get(i)+"%");
					}
				}
				if(null !=SearchDriverCd && SearchDriverCd.size()>0) {
					for(int i=0;i<SearchDriverCd.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, ""+SearchDriverCd.get(i)+"");
					}
				}
				if(null !=SearchDriverName && SearchDriverName.size()>0) {
					for(int i=0;i<SearchDriverName.size();i++) {
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverName.get(i)+"%");
						StmtCount = StmtCount+1;
						stmt01.setString(StmtCount, "%"+SearchDriverName.get(i)+"%");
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
				
				rset01 = stmt01.executeQuery();
				
				rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtCourseDeliveryMSTRt());
				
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