public class M100_CourseDeliveryMSTRt{
	
	static final int ColWhCd			=  0;
	static final int ColWHName			=  1;
	static final int ColCourseGpCd	=  2;
	static final int ColCourseGpName	=  3;
	static final int ColCourseCd		=  4;
	static final int ColCourseName	=  5;
	static final int ColDeliCd			=  6;
	static final int ColDeliName		=  7;
	static final int ColEntryDate		=  8;
	static final int ColUpdateDate	=  9;
	static final int ColEntryUser		= 10;
	static final int ColUpdateUser	= 11;
	static final int ColCourseOrder	= 12;
	
	public static Object[][] RtCourseDeliveryMSTRt(){
		Object[][] RtCourseDeliveryMSTRt	={
						 {"WhCd"					,ColWhCd				,"String"		,"出発倉庫コード"		,"Key"	}
						,{"WHName"					,ColWHName				,"String"		,"出荷倉庫名"			,""		}
						,{"CourseGpCd"				,ColCourseGpCd		,"String"		,"コースグループCD"		,"Key"	}
						,{"CourseGpName"			,ColCourseGpName		,"String"		,"コースグループ名"		,""		}
						,{"CourseCd"				,ColCourseCd			,"String"		,"コースCd"				,""		}
						,{"CourseName"				,ColCourseName		,"String"		,"コース名"				,""		}
						,{"DeliCd"					,ColDeliCd				,"String"		,"届先Cd"				,"Key"	}
						,{"DeliName"				,ColDeliName			,"String"		,"届先名"				,""		}
						,{"EntryDate"				,ColEntryDate			,"String"		,"登録日"				,""		}
						,{"UpdateDate"				,ColUpdateDate		,"String"		,"更新日"				,""		}
						,{"EntryUser"				,ColEntryUser			,"String"		,"登録者"				,""		}
						,{"UpdateUser"				,ColUpdateUser		,"String"		,"更新者"				,""		}
						,{"CourseOrder"				,ColCourseOrder		,"int"			,"コース配送順序"		,""		}
						};
		
		RtCourseDeliveryMSTRt = B100_LanguageControl.RtControl(RtCourseDeliveryMSTRt);
		
		return RtCourseDeliveryMSTRt;
	}
	
	public static Object[][] CourseDeliveryMSTRt(){
		Object[][] rt = new Object[0][RtCourseDeliveryMSTRt().length];
		String sql	= "select "
				+"(KM0124_CourseDeliveryMST.WhCd) as WhCd,\n"
				+"max(WH.WHName) as WHName,\n"
				+"(KM0124_CourseDeliveryMST.CourseGpCd) as CourseGpCd,\n"
				+"max(KM0122_CourseGlpMST.CourseGpName) as CourseGpName,\n"
				+"(KM0124_CourseDeliveryMST.CourseCd) as CourseCd,\n"
				+"max(KM0123_CourseMST.CourseName) as CourseName,\n"
				/*
				+"(KM0124_CourseDeliveryMST.DeliCd"					,ColDeliCd				,"String"		,"届先Cd"				,"Key"	}
				+"max(KM0040_DELIVERYMST.DEName01) as DeliName"				,ColDeliName			,"String"		,"届先名"				,""		}
				+"max(KM0124_CourseDeliveryMST.EntryDate"				,ColEntryDate			,"String"		,"登録日"				,""		}
				+"max(KM0124_CourseDeliveryMST.UpdateDate"				,ColUpdateDate		,"String"		,"更新日"				,""		}
				+"max(KM0124_CourseDeliveryMST.EntryUser"				,ColEntryUser			,"String"		,"登録者"				,""		}
				+"max(KM0124_CourseDeliveryMST.UpdateUser"				,ColUpdateUser		,"String"		,"更新者"				,""		}
				+"max(KM0124_CourseDeliveryMST.CourseOrder"				,ColCourseOrder		,"int"			,"コース配送順序"		,""		}
				*/
				
				
				+"(KM0123_CourseMST.DriverWhCd) as DriverWhCd,\n"
				+"(DWH.WHName) as DriverWhName,\n"
				+"(KM0123_CourseMST.DriverCompanyCd) as DriverCompanyCd,\n"
				+"(KM0070_SHIPPINGCOMPANYMST.ShippingCompanyName01) as DriverCompanyName,\n"
				+"(KM0123_CourseMST.DriverCd) as DriverCd,\n"
				+"(KM0020_USERMST.UserName01) as DriverName,\n"
				+"(KM0123_CourseMST.SetBinNo) as SetBinNo,\n"
				+"(KM0123_CourseMST.EntryDate) as EntryDate,\n"
				+"(KM0123_CourseMST.UpdateDate) as UpdateDate,\n"
				+"(KM0123_CourseMST.EntryUser) as EntryUser,\n"
				+"(KM0123_CourseMST.UpdateUser) as UpdateUser,\n"
				+"(KM0123_CourseMST.OnePitOneDeliveryFg) as OnePitOneDeliveryFg \n"
				
				+ " from "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0124_CourseDeliveryMST \n"
				
				
				
				+ " left outer join "+A00000_Main.MySqlDefaultSchemaNYANKO+".KM0040_DELIVERYMST"
				+ " on(KM0124_CourseDeliveryMST.DeliCd=KM0040_DELIVERYMST.DECD)";
		
		sql = "group by KM0124_CourseDeliveryMST.WhCd,KM0124_CourseDeliveryMST.CourseGpCd,KM0124_CourseDeliveryMST.CourseCd,KM0124_CourseDeliveryMST.DeliCd";
		
		return rt;
	}
}