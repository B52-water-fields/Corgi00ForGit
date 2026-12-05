import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class M100_CourseGlpMSTRt{
	/*
	コピペ用
	ArrayList<String>SearchWhCd				= new ArrayList<String>();
	ArrayList<String>SearchWHName			= new ArrayList<String>();
	ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
	ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
	ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
	ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
	ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
	ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
	boolean AllSearch = false;
	
	Object[][] CourseGlpMSTRt	= M100_CourseGlpMSTRt.CourseGlpMSTRt(
			SearchWhCd
			,SearchWHName
			,SearchCourseGpCd
			,SearchCourseGpName
			,SearchEntryDateStr
			,SearchEntryDateEnd
		 	,SearchUpdateDateStr
		 	,SearchUpdateDateEnd
			,AllSearch
			);
			
	String GetWhCd			= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColWhCd];
	String GetWHName		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColWHName];
	String GetCourseGpCd	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColCourseGpCd];
	String GetCourseGpName	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColCourseGpName];
	String GetEntryDate		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColEntryDate];
	String GetUpdateDate	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColUpdateDate];
	String GetEntryUser		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColEntryUser];
	String GetUpdateUser	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColUpdateUser];
	
	*/
	
	static final int ColWhCd				=  0;
	static final int ColWHName				=  1;
	static final int ColCourseGpCd		=  2;
	static final int ColCourseGpName		=  3;
	static final int ColEntryDate			=  4;
	static final int ColUpdateDate		=  5;
	static final int ColEntryUser			=  6;
	static final int ColUpdateUser		=  7;
	
	static final int ColSearchWhCd			=  0;
	static final int ColSearchWHName			=  1;
	static final int ColSearchCourseGpCd		=  2;
	static final int ColSearchCourseGpName	=  3;
	static final int ColSearchEntryDateStr	=  4;
	static final int ColSearchEntryDateEnd	=  5;
	static final int ColSearchUpdateDateStr	=  6;
	static final int ColSearchUpdateDateEnd	=  7;
	
	public static Object[][] RtCourseGlpMSTRt(){
		Object[][] RtCourseGlpMSTRt = {
					  {"WhCd"					,ColWhCd				,"String"		,"出荷倉庫CD"			,"Key"	}
					 ,{"WHName"					,ColWHName				,"String"		,"出荷倉庫名"			,""		}
					 ,{"CourseGpCd"				,ColCourseGpCd		,"String"		,"コースグループCD"		,"Key"	}
					 ,{"CourseGpName"			,ColCourseGpName		,"String"		,"コースグループ名"		,""		}
					 ,{"EntryDate"				,ColEntryDate			,"DateTime"		,"登録日"				,""		}
					 ,{"UpdateDate"				,ColUpdateDate		,"DateTime"		,"更新日"				,""		}
					 ,{"EntryUser"				,ColEntryUser			,"String"		,"登録者"				,""		}
					 ,{"UpdateUser"				,ColUpdateUser		,"String"		,"更新者"				,""		}
					};
		
		RtCourseGlpMSTRt = B100_LanguageControl.RtControl(RtCourseGlpMSTRt);
		
		return RtCourseGlpMSTRt;
	}

	public static Object[][] DefinitionRt(){
		Object[][] Definition = {
					 {"String"		,null	,"Exact"			,ColSearchWhCd				,B100_DefaultVariable.SearchWhList	,"出荷倉庫CD"			,""		}
					,{"String"		,null	,"Partial"			,ColSearchWHName				,""										,"出荷倉庫名"			,""		}
					,{"String"		,null	,"Exact"			,ColSearchCourseGpCd			,""										,"コースグループCD"		,""		}
					,{"String"		,null	,"Partial"			,ColSearchCourseGpName		,""										,"コースグループ名"		,""		}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateStr		,""										,"登録日"				,"開始"	}
					,{"DateTime"	,null	,"RangeStr"			,ColSearchEntryDateEnd		,""										,"登録日"				,"終了"	}
				 	,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateStr		,""										,"更新日"				,"開始"	}
				 	,{"DateTime"	,null	,"RangeEnd"			,ColSearchUpdateDateEnd		,""										,"更新日"				,"終了"	}
					};		
		
		Definition = B100_LanguageControl.DefinitionControl(Definition);
		
		return Definition;
	}
	public static Object[][] CourseGlpMSTRt(
			 ArrayList<String>SearchWhCd
			,ArrayList<String>SearchWHName
			,ArrayList<String>SearchCourseGpCd
			,ArrayList<String>SearchCourseGpName
			,ArrayList<String>SearchEntryDateStr
			,ArrayList<String>SearchEntryDateEnd
		 	,ArrayList<String>SearchUpdateDateStr
		 	,ArrayList<String>SearchUpdateDateEnd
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
					SearchWhCd			= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchWHName:	
					SearchWHName		= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchCourseGpCd:	
					SearchCourseGpCd	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchCourseGpName:	
					SearchCourseGpName	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryDateStr:	
					SearchEntryDateStr	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchEntryDateEnd:	
					SearchEntryDateEnd	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateStr:	
					SearchUpdateDateStr	= (ArrayList<String>)Definition[i][1];
					break;
				case ColSearchUpdateDateEnd:	
					SearchUpdateDateEnd	= (ArrayList<String>)Definition[i][1];
					break;
				default:
					break;
			}
		}
		Object[][] rt = CourseGlpMSTRtMain(
				 SearchWhCd
				,SearchWHName
				,SearchCourseGpCd
				,SearchCourseGpName
				,SearchEntryDateStr
				,SearchEntryDateEnd
			 	,SearchUpdateDateStr
			 	,SearchUpdateDateEnd
				,AllSearch
				);
		
		return rt;
	}
	
	private static Object[][] CourseGlpMSTRtMain(
			 ArrayList<String>SearchWhCd
			,ArrayList<String>SearchWHName
			,ArrayList<String>SearchCourseGpCd
			,ArrayList<String>SearchCourseGpName
			,ArrayList<String>SearchEntryDateStr
			,ArrayList<String>SearchEntryDateEnd
		 	,ArrayList<String>SearchUpdateDateStr
		 	,ArrayList<String>SearchUpdateDateEnd
			,boolean AllSearch
			){
		
		boolean SearchKick = false;
		if(AllSearch) {SearchKick = true;}
		
		Object[][] rt = new Object[0][RtCourseGlpMSTRt().length];
		
		String sql = "select "
				+"(KM0122_CourseGlpMST.WhCd) as WhCd,\n"
				+"(WH.WHName) as WHName,\n"
				+"(KM0122_CourseGlpMST.CourseGpCd) as CourseGpCd,\n"
				+"(KM0122_CourseGlpMST.CourseGpName) as CourseGpName,\n"
				+"(KM0122_CourseGlpMST.EntryDate) as EntryDate,\n"
				+"(KM0122_CourseGlpMST.UpdateDate) as UpdateDate,\n"
				+"(KM0122_CourseGlpMST.EntryUser) as EntryUser,\n"
				+"(KM0122_CourseGlpMST.UpdateUser) as UpdateUser \n"
				
				+" from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0122_CourseGlpMST \n"
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0010_WHMST as WH"
				+ " on(KM0122_CourseGlpMST.WhCd = "+"WH.WHCD)\n"
				
				+ " where 1=1 \n";
		
		if(null !=SearchWhCd && SearchWhCd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchWhCd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.WhCd =?";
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
				sql = sql + " KM0122_CourseGlpMST.CourseGpCd =?";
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
		
		if(null !=SearchEntryDateStr && SearchEntryDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.EntryDate >=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchEntryDateEnd && SearchEntryDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchEntryDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.EntryDate <=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchUpdateDateStr && SearchUpdateDateStr.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateStr.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.UpdateDate >=?";
			}
			sql = sql +")\n";
		}
		
		if(null !=SearchUpdateDateEnd && SearchUpdateDateEnd.size()>0) {
			SearchKick = true;
			sql = sql +"and(";
			for(int i=0;i<SearchUpdateDateEnd.size();i++) {
				if(i>0) {sql=sql+" or ";}
				sql = sql + " KM0122_CourseGlpMST.UpdateDate <=?";
			}
			sql = sql +")\n";
		}
		
		sql = sql + " order by KM0122_CourseGlpMST.WhCd,KM0122_CourseGlpMST.CourseGpCd \n";
		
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
				
				rt = B100_RtObjectCreate.B100_RtObjectCreate(rset01,RtCourseGlpMSTRt());
				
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