import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_AssortSet_00_Main{
	//配車コース設定
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	//届先別配車対象
	static final int ColTgtFg					= 0;
	static final int ColTgtDeliName			= 1;
	static final int ColTgtDeliAdd			= 2;
	static final int ColTgtStatus				= 3;
	static final int ColTgtWeight				= 4;
	static final int ColTgtSize				= 5;
	static final int ColTgtQty					= 6;
	static final int ColTgtSetCourseCd		= 7;
	static final int ColTgtSetCourseName		= 8;
	static final int ColTgtSetCourseEda		= 9;
	static final int ColTgtDeliCd				=10;
	static final int ColTgtSetCourseGpCd		=11;
	static final int ColTgtSetCourseGpName	=12;
	static final int ColTgtDeliPost			=13;
	static final int ColTgtDeliJIS			=14;
	static final int ColTgtSeq					=15;
	static final int ColTgtDeliveryTypeCd01	=16;
	static final int ColTgtDeliTypeName		=17;
	static final int ColTgtDeliveryTypeCd02	=18;
	static final int ColTgtDeliTypeName02	=19;
	static final int ColTgtDeliveryTypeCd03	=20;
	static final int ColTgtDeliTypeName03	=21;
	static final int ColTgtDeliveryTypeCd04	=22;
	static final int ColTgtDeliTypeName04	=23;
	static final int ColTgtDeliveryTypeCd05	=24;
	static final int ColTgtDeliTypeName05	=25;
	
	
	//伝票別配車対象
	static final int ColTgtMsFg				= 0;
	static final int ColTgtMsCLName01			= 1;
	static final int ColTgtMstStatus			= 2;
	static final int ColTgtMsClDeliNo			= 3;
	static final int ColTgtMsTotalWeight		= 4;
	static final int ColTgtMsTotalSize		= 5;
	static final int ColTgtMsTotalQty			= 6;
	static final int ColTgtMsCourseCD			= 7;
	static final int ColTgtMsCourseName		= 8;
	static final int ColTgtMsCourseCDEda		= 9;
	static final int ColTgtMsDeliName			=10;
	static final int ColTgtMsCourseGpCd		=11;
	static final int ColTgtMsCourseGpName	=12;
	static final int ColTgtMsInvoiceWhCd		=13;
	static final int ColTgtMsClCd				=14;
	static final int ColTgtMsOkuriNo			=15;
	static final int ColTgtMsSeq				=16;
	

	//割付コース一覧用
	static final int ColCourseListFg				= 0;
	static final int ColCourseListCourseName		= 1;
	static final int ColCourseListCourseCDEda	= 2;
	static final int ColCourseListDelicount		= 3;
	static final int ColCourseListOrdercount		= 4;
	static final int ColCourseListWeight			= 5;
	static final int ColCourseListSize			= 6;
	static final int ColCourseListQty				= 7;
	static final int ColCourseListCourseGpCd		= 8;
	static final int ColCourseListCourseGpName	= 9;
	static final int ColCourseListCourseCd		=10;
	
	
	
	//割付コース内訳表示用
	static final int ColCourseMsFg				= 0;
	static final int ColCourseMsCLName01			= 1;
	static final int ColCourseMsDeliName			= 2;
	static final int ColCourseMsWeight			= 3;
	static final int ColCourseMsSize				= 4;
	static final int ColCourseMsQty				= 5;
	static final int ColCourseMsSPPlanDate		= 6;
	static final int ColCourseMsSPTimeFG			= 7;
	static final int ColCourseMsTimeStr			= 8;
	static final int ColCourseMsTimeEnd			= 9;
	static final int ColCourseMsCom01				=10;
	static final int ColCourseMsCom02				=11;
	static final int ColCourseMsCom03				=12;
	static final int ColCourseMsCom04				=13;
	static final int ColCourseMsCom05				=14;
	static final int ColCourseMsDeliCd			=15;
	static final int ColCourseMsDeliAdd			=16;
	static final int ColCourseMsClCd				=17;
	static final int ColCourseMsInvoiceWhCd		=18;
	static final int ColCourseMsOkuriNo			=19;
	static final int ColCourseMsSeq				=20;
	static final int ColCourseMsCourseTgt		=21;
	static final int ColCourseMsStatus			=22;
	
	static final int ColSourceSetKey				= T100_OkuriHdRt.RtOkuriHdRt().length+0;
	static final int ColSourceSetCourseGpCd		= T100_OkuriHdRt.RtOkuriHdRt().length+1;
	static final int ColSourceSetCourseCD		= T100_OkuriHdRt.RtOkuriHdRt().length+2;
	static final int ColSourceSetCourseCDEda		= T100_OkuriHdRt.RtOkuriHdRt().length+3;
	static final int ColSourceSetCourseGpName	= T100_OkuriHdRt.RtOkuriHdRt().length+4;
	static final int ColSourceSetCourseName		= T100_OkuriHdRt.RtOkuriHdRt().length+5;
	static final int ColSourceSetCourseTgt		= T100_OkuriHdRt.RtOkuriHdRt().length+6;
	
	static int MaxSeq	= 0;
	static boolean MsViewMode	= false;
	static boolean CourseMsViewMode = false;

	private static Object[][] RtAssortSetMainTgtData(){
		Object[][] Rt	= {
				 {"TgtFg"					,ColTgtFg						,"String"		,"Fg"				,""		}
				,{"TgtDeliCd"				,ColTgtDeliCd					,"String"		,"届先CD"			,""		}
				,{"TgtDeliName"				,ColTgtDeliName				,"String"		,"届先名"			,""		}
				,{"TgtDeliAdd"				,ColTgtDeliAdd				,"String"		,"住所"				,""		}
				,{"TgtWeight"				,ColTgtWeight					,"float"		,"総重量"			,""		}
				,{"TgtSize"					,ColTgtSize					,"float"		,"総サイズ"			,""		}
				,{"TgtQty"					,ColTgtQty						,"int"			,"総個数"			,""		}
				,{"TgtSetCourseCd"			,ColTgtSetCourseCd			,"String"		,"コースCD"			,""		}
				,{"TgtSetCourseName"		,ColTgtSetCourseName			,"String"		,"コース名"			,""		}
				,{"TgtSetCourseEda"			,ColTgtSetCourseEda			,"int"			,"コース枝番"		,""		}
				,{"TgtSetCourseGpCd"		,ColTgtSetCourseGpCd			,"String"		,"コースグループCD"	,""		}
				,{"TgtSetCourseGpName"		,ColTgtSetCourseGpName		,"String"		,"コースグループ名"	,""		}
				,{"TgtDeliPost"				,ColTgtDeliPost				,"String"		,"郵便番号"			,""		}
				,{"TgtDeliJIS"				,ColTgtDeliJIS				,"String"		,"市区町村CD"		,""		}
				,{"TgtSeq"					,ColTgtSeq						,"int"			,"配車KEY"			,"Key"	}
				,{"ColTgtDeliveryTypeCd01"	,ColTgtDeliveryTypeCd01		,"String"		,"運送タイプ01"		,""		}
				,{"ColTgtDeliTypeName"		,ColTgtDeliTypeName			,"String"		,"運送タイプ名01"	,""		}
				,{"ColTgtDeliveryTypeCd02"	,ColTgtDeliveryTypeCd02		,"String"		,"運送タイプ02"		,""		}
				,{"ColTgtDeliTypeName02"	,ColTgtDeliTypeName02		,"String"		,"運送タイプ名02"	,""		}
				,{"ColTgtDeliveryTypeCd03"	,ColTgtDeliveryTypeCd03		,"String"		,"運送タイプ03"		,""		}
				,{"ColTgtDeliTypeName03"	,ColTgtDeliTypeName03		,"String"		,"運送タイプ名03"	,""		}
				,{"ColTgtDeliveryTypeCd04"	,ColTgtDeliveryTypeCd04		,"String"		,"運送タイプ04"		,""		}
				,{"ColTgtDeliTypeName04"	,ColTgtDeliTypeName04		,"String"		,"運送タイプ名04"	,""		}
				,{"ColTgtDeliveryTypeCd05"	,ColTgtDeliveryTypeCd05		,"String"		,"運送タイプ05"		,""		}
				,{"ColTgtDeliTypeName05"	,ColTgtDeliTypeName05		,"String"		,"運送タイプ名05"	,""		}
				,{"TgtStatus"				,ColTgtStatus					,"int"			,"配送状況"			,""		}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	private static Object[][] RtAssortSetTgtDataMs(){
		Object[][] Rt	= {
				 {"TgtMsFg"					,ColTgtMsFg					,"String"		,"Fg"						,""		}
				,{"TgtMsCLName01"			,ColTgtMsCLName01				,"String"		,"荷主名"					,""		}
				,{"TgtMstStatus"			,ColTgtMstStatus				,"int"			,"配送状況"					,""		}
				,{"TgtMsClDeliNo"			,ColTgtMsClDeliNo				,"String"		,"荷主管理番号"				,""		}
				,{"TgtMsTotalWeight"		,ColTgtMsTotalWeight			,"float"		,"荷物重量(kg)"				,""		}
				,{"TgtMsTotalSize"			,ColTgtMsTotalSize			,"float"		,"荷物サイズ"				,""		}
				,{"TgtMsTotalQty"			,ColTgtMsTotalQty				,"int"			,"個口数"					,""		}
				,{"TgtMsCourseCD"			,ColTgtMsCourseCD				,"String"		,"コースCD"					,""		}
				,{"TgtMsCourseName"			,ColTgtMsCourseName			,"String"		,"コース名"					,""		}
				,{"TgtMsCourseCDEda"		,ColTgtMsCourseCDEda			,"int"			,"コース枝番"				,""		}
				,{"TgtMsDeliName"			,ColTgtMsDeliName				,"String"		,"届先名"					,""		}
				,{"TgtMsCourseGpCd"			,ColTgtMsCourseGpCd			,"String"		,"コースグループCD"			,""		}
				,{"TgtMsCourseGpName"		,ColTgtMsCourseGpName		,"String"		,"コースグループ名"			,""		}
				,{"TgtMsInvoiceWhCd"		,ColTgtMsInvoiceWhCd			,"String"		,"倉庫コード"				,"Key"	}
				,{"TgtMsClCd"				,ColTgtMsClCd					,"String"		,"荷主コード"				,"Key"	}
				,{"TgtMsOkuriNo"			,ColTgtMsOkuriNo				,"String"		,"送り状番号"				,"Key"	}
				,{"TgtMsSeq"				,ColTgtMsSeq					,"int"			,"配車KEY"					,"Key"	}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	private static Object[][] RtCourseList(){
		Object[][] Rt	= {
				 {"CourseListFg"				,ColCourseListFg				,"String"		,"Fg"						,""		}
				,{"CourseListCourseName"		,ColCourseListCourseName		,"String"		,"コース名"					,""		}
				,{"CourseListCourseCDEda"		,ColCourseListCourseCDEda	,"int"			,"コース枝番"				,"Key"	}
				,{"CourseListDelicount"			,ColCourseListDelicount		,"int"			,"届先件数"					,""		}
				,{"CourseListOrdercount"		,ColCourseListOrdercount		,"int"			,"届伝票枚数"				,""		}
				,{"CourseListlWeight"			,ColCourseListWeight			,"float"		,"荷物重量(kg)"				,""		}
				,{"CourseListlSize"				,ColCourseListSize			,"float"		,"荷物サイズ"				,""		}
				,{"CourseListQty"				,ColCourseListQty				,"int"			,"個口数"					,""		}
				,{"CourseListCourseGpCd"		,ColCourseListCourseGpCd		,"String"		,"コースグループCD"			,"Key"	}
				,{"CourseListCourseGpName"		,ColCourseListCourseGpName	,"String"		,"コースグループ名"			,""		}
				,{"CourseListCourseCd"			,ColCourseListCourseCd		,"String"		,"コースCD"					,"Key"	}
				};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	private static Object[][] RtCourseMs(){
		Object[][] Rt	= {
				 {"CourseMsFg"			,ColCourseMsFg			,"String"		,"Fg"				,""		}
				,{"CourseMsCLName01"	,ColCourseMsCLName01		,"String"		,"荷主名"			,""		}
				,{"CourseMsDeliName"	,ColCourseMsDeliName		,"String"		,"届先名"			,""		}
				,{"CourseMsWeight"		,ColCourseMsWeight		,"float"		,"荷物重量(kg)"		,""		}
				,{"CourseMsSize"		,ColCourseMsSize			,"float"		,"荷物サイズ"		,""		}
				,{"CourseMsQty"			,ColCourseMsQty			,"int"			,"個口数"			,""		}
				,{"CourseMsSPPlanDate"	,ColCourseMsSPPlanDate	,"Date"			,"納品指定日"		,""		}
				,{"CourseMsSPTimeFG"	,ColCourseMsSPTimeFG		,"String"		,"納品時間区分"		,""		}
				,{"CourseMsTimeStr"		,ColCourseMsTimeStr		,"String"		,"指定時間開始"		,""		}
				,{"CourseMsTimeEnd"		,ColCourseMsTimeEnd		,"String"		,"指定時間終了"		,""		}
				,{"CourseMsCom01"		,ColCourseMsCom01			,"String"		,"コメント1"		,""		}
				,{"CourseMsCom02"		,ColCourseMsCom02			,"String"		,"コメント2"		,""		}
				,{"CourseMsCom03"		,ColCourseMsCom03			,"String"		,"コメント3"		,""		}
				,{"CourseMsCom04"		,ColCourseMsCom04			,"String"		,"コメント4"		,""		}
				,{"CourseMsCom05"		,ColCourseMsCom05			,"String"		,"コメント5"		,""		}
				,{"CourseMsDeliCd"		,ColCourseMsDeliCd		,"String"		,"届先CD"			,""		}
				,{"CourseMsDeliAdd"		,ColCourseMsDeliAdd		,"String"		,"届先住所"			,""		}
				,{"CourseMsInvoiceWhCd"	,ColCourseMsInvoiceWhCd	,"String"		,"倉庫CD"			,"Key"	}
				,{"CourseMsClCd"		,ColCourseMsClCd			,"String"		,"荷主CD"			,"Key"	}
				,{"CourseMsOkuriNo"		,ColCourseMsOkuriNo		,"String"		,"送り状番号"		,"Key"	}
				,{"CourseMsSeq"			,ColCourseMsSeq			,"String"		,"配車KEY"			,"Key"	}
				,{"CourseMsCourseTgt"	,ColCourseMsCourseTgt	,"String"		,"配車対象区分"		,""		}
				,{"CourseMsStatus"		,ColCourseMsStatus		,"String"		,"配送状況"			,""		}
		};
		Rt = B100_LanguageControl.RtControl(Rt);
		return Rt;
	}
	
	
	public static void AssortSet(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		
		//出荷予定日と倉庫を絞り込んで対象候補絞る
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x+10,y+10,600,400,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});
		
		String TomorrowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		
		Object[][] PrefecuturesRt = M100_PostMstRt.PrefecuturesRt();
		
		final String[][] PrefecuturesSelectList	= new String[3][PrefecuturesRt.length+1];
		
		PrefecuturesSelectList[0][0]	= "未指定";
		PrefecuturesSelectList[1][0]	= "";
		PrefecuturesSelectList[2][0]	= "";
		
		for(int i=0;i<PrefecuturesRt.length;i++) {
			String GetPREFECTURES_CD	=(String)PrefecuturesRt[i][M100_PostMstRt.ColPrefecuturesRtPREFECTURES_CD];	//県CD
			String GetPREFECTURES		=(String)PrefecuturesRt[i][M100_PostMstRt.ColPrefecuturesRtPREFECTURES];		//県名
			
			PrefecuturesSelectList[0][i+1]	= "("+GetPREFECTURES_CD+")"+GetPREFECTURES;
			PrefecuturesSelectList[1][i+1]	= GetPREFECTURES_CD;
			PrefecuturesSelectList[2][i+1]	= GetPREFECTURES;
		}
		
		//検索条件パネル
		JPanel PN_Search00 = B100_FrameParts.JPanelSet(10,40,560,300,"White");
		JLabel PN_Search00Label = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search00.add(PN_Search00Label);
		main_fm.add(PN_Search00);
		
		JLabel LB_SearchPlandate	= B100_FrameParts.JLabelSet(  0, 50,150,20,"出荷予定日:"		,11,1);
		JLabel LB_SearchWhCd		= B100_FrameParts.JLabelSet(  0, 75,150,20,"出荷倉庫:"			,11,1);
		JLabel LB_SearchClGpCD		= B100_FrameParts.JLabelSet(  0,100,150,20,"荷主グループ:"		,11,1);
		
		JLabel LB_PrefecuturesSelect01		= B100_FrameParts.JLabelSet(  0,125,150,20,"対象県01:"		,11,1);
		JLabel LB_PrefecuturesSelect02		= B100_FrameParts.JLabelSet(  0,150,150,20,"対象県02:"		,11,1);
		JLabel LB_PrefecuturesSelect03		= B100_FrameParts.JLabelSet(  0,175,150,20,"対象県03:"		,11,1);
		JLabel LB_PrefecuturesSelect04		= B100_FrameParts.JLabelSet(  0,200,150,20,"対象県04:"		,11,1);
		JLabel LB_PrefecuturesSelect05		= B100_FrameParts.JLabelSet(  0,225,150,20,"対象県05:"		,11,1);
		
		final JFormattedTextField TB_SearchPlandate	= B100_FrameParts.JFormattedTextFieldSet(	150, 50, 70,20,TomorrowDate	,11,0,"YYYY/MM/DD");
		final JComboBox TB_SearchWhCd				= B100_FrameParts.JComboBoxSet(				150, 75,250,20,B100_DefaultVariable.WhList[0],11);
		final JComboBox TB_SearchClGpCD				= B100_FrameParts.JComboBoxSet(				150,100,250,20,B100_DefaultVariable.SearchClGpList[0],11);
		
		final JComboBox TB_PrefecuturesSelect01		= B100_FrameParts.JComboBoxSet(				150,125,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect02		= B100_FrameParts.JComboBoxSet(				150,150,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect03		= B100_FrameParts.JComboBoxSet(				150,175,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect04		= B100_FrameParts.JComboBoxSet(				150,200,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect05		= B100_FrameParts.JComboBoxSet(				150,225,150,20,PrefecuturesSelectList[0],11);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],A00000_Main.ClWh,true));		//倉庫コード
		TB_SearchClGpCD.setSelectedIndex(0);
		TB_PrefecuturesSelect01.setSelectedIndex(0);
		TB_PrefecuturesSelect02.setSelectedIndex(0);
		TB_PrefecuturesSelect03.setSelectedIndex(0);
		TB_PrefecuturesSelect04.setSelectedIndex(0);
		TB_PrefecuturesSelect05.setSelectedIndex(0);
		
		JButton TB_SearchPlandateAfterBtn   	= B100_FrameParts.BtnSet( 220, 50,40,10,"▲",6);
	    JButton TB_SearchPlandateBeforeBtn   	= B100_FrameParts.BtnSet( 220, 60,40,10,"▼",6);
	    
	    PN_Search00.add(LB_SearchPlandate);
	    PN_Search00.add(LB_SearchWhCd);
	    PN_Search00.add(LB_SearchClGpCD);
	    
	    PN_Search00.add(LB_PrefecuturesSelect01);
	    PN_Search00.add(LB_PrefecuturesSelect02);
	    PN_Search00.add(LB_PrefecuturesSelect03);
	    PN_Search00.add(LB_PrefecuturesSelect04);
	    PN_Search00.add(LB_PrefecuturesSelect05);
		
	    PN_Search00.add(TB_SearchPlandate);
	    PN_Search00.add(TB_SearchWhCd);
	    PN_Search00.add(TB_SearchClGpCD);
	    
	    PN_Search00.add(TB_PrefecuturesSelect01);
	    PN_Search00.add(TB_PrefecuturesSelect02);
	    PN_Search00.add(TB_PrefecuturesSelect03);
	    PN_Search00.add(TB_PrefecuturesSelect04);
	    PN_Search00.add(TB_PrefecuturesSelect05);
		
	    PN_Search00.add(TB_SearchPlandateAfterBtn);
	    PN_Search00.add(TB_SearchPlandateBeforeBtn);
	    
	    TB_SearchPlandateAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchPlandate);
			}
		});
        
	    TB_SearchPlandateBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchPlandate);
			}
		});
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String TgtPlandate	= TB_SearchPlandate.getText();
					String TgtWhCd		= B100_DefaultVariable.WhList[1][TB_SearchWhCd.getSelectedIndex()];
					String TgtClGpCD	= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					
					String TgtPrefecuturesSelect01	= PrefecuturesSelectList[1][TB_PrefecuturesSelect01.getSelectedIndex()];
					String TgtPrefecuturesSelect02	= PrefecuturesSelectList[1][TB_PrefecuturesSelect02.getSelectedIndex()];
					String TgtPrefecuturesSelect03	= PrefecuturesSelectList[1][TB_PrefecuturesSelect03.getSelectedIndex()];
					String TgtPrefecuturesSelect04	= PrefecuturesSelectList[1][TB_PrefecuturesSelect04.getSelectedIndex()];
					String TgtPrefecuturesSelect05	= PrefecuturesSelectList[1][TB_PrefecuturesSelect05.getSelectedIndex()];
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					AssortSetMain(0,0,TgtPlandate,TgtWhCd,TgtClGpCD,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05);
					
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});

	}
	
	private static void AssortSetMain(int x,int y,String TgtPlandate,String TgtWhCd,String TgtClGpCD
			,String TgtPrefecuturesSelect01,String TgtPrefecuturesSelect02,String TgtPrefecuturesSelect03,String TgtPrefecuturesSelect04,String TgtPrefecuturesSelect05) {
		RenewFg = false;
		
		MaxSeq	= 0;
		MsViewMode	= false;
		
		String TomorrowDate = B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0];
		
		Object[][] PrefecuturesRt = M100_PostMstRt.PrefecuturesRt();
		
		final String[][] PrefecuturesSelectList	= new String[3][PrefecuturesRt.length+1];
		
		PrefecuturesSelectList[0][0]	= "未指定";
		PrefecuturesSelectList[1][0]	= "";
		PrefecuturesSelectList[2][0]	= "";
		
		for(int i=0;i<PrefecuturesRt.length;i++) {
			String GetPREFECTURES_CD	=(String)PrefecuturesRt[i][M100_PostMstRt.ColPrefecuturesRtPREFECTURES_CD];	//県CD
			String GetPREFECTURES		=(String)PrefecuturesRt[i][M100_PostMstRt.ColPrefecuturesRtPREFECTURES];		//県名
			
			PrefecuturesSelectList[0][i+1]	= "("+GetPREFECTURES_CD+")"+GetPREFECTURES;
			PrefecuturesSelectList[1][i+1]	= GetPREFECTURES_CD;
			PrefecuturesSelectList[2][i+1]	= GetPREFECTURES;
		}
		
		if(null==TgtPlandate	|| "".equals(TgtPlandate	)) {TgtPlandate	= TomorrowDate;}
		if(null==TgtWhCd		|| "".equals(TgtWhCd		)) {TgtWhCd		= A00000_Main.ClWh;}
		if(null==TgtClGpCD		|| "".equals(TgtClGpCD		)) {TgtClGpCD	= "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1300,800,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn 		= B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		main_fm.add(entry_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00一時配車（コース設定）.png");
			}
		});

		Object[] OkuriMsSearchSubFm	= WT200_OkuriMsSearchSubFm.OkuriMsSearchSubFm(x+10,y+10,"","","HS",false);
		Object[][] CourseGlpMSTRt	= CourseGlpMSTRt(TgtWhCd);
		
		final String[][] SelectCoueseGlp	= new String[3][CourseGlpMSTRt.length+1];
		SelectCoueseGlp[0][0]	= "未指定";
		SelectCoueseGlp[1][0]	= "";
		SelectCoueseGlp[2][0]	= "";
		
		for(int i=0;i<CourseGlpMSTRt.length;i++) {
			String GetWhCd			= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColWhCd];
			String GetWHName		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColWHName];
			String GetCourseGpCd	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColCourseGpCd];
			String GetCourseGpName	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColCourseGpName];
			String GetEntryDate		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColEntryDate];
			String GetUpdateDate	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColUpdateDate];
			String GetEntryUser		= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColEntryUser];
			String GetUpdateUser	= (String)CourseGlpMSTRt[i][M100_CourseGlpMSTRt.ColUpdateUser];
			
			SelectCoueseGlp[0][i+1]	= "("+GetCourseGpCd+")"+GetCourseGpName;
			SelectCoueseGlp[1][i+1]	= GetCourseGpCd;
			SelectCoueseGlp[2][i+1]	= GetCourseGpName;
		}
		
		final ArrayList<String>	SelectCourse_CourseGlpCd	= new ArrayList<String>();
		final ArrayList<String>	SelectCourse_CourseGlpName	= new ArrayList<String>();
		final ArrayList<String>	SelectCourse_CourseCd		= new ArrayList<String>();
		final ArrayList<String>	SelectCourse_CourseName		= new ArrayList<String>();
		
		final ArrayList<String>	SelectCourseDelivery_CourseGlpCd	= new ArrayList<String>();
		final ArrayList<String>	SelectCourseDelivery_CourseGlpName	= new ArrayList<String>();
		final ArrayList<String>	SelectCourseDelivery_CourseCd		= new ArrayList<String>();
		final ArrayList<String>	SelectCourseDelivery_CourseName		= new ArrayList<String>();
		final ArrayList<String>	SelectCourseDelivery_DeliCd			= new ArrayList<String>();
		
		//検索条件パネル
		JPanel PN_Search00 = B100_FrameParts.JPanelSet(10,40,1260, 50,"White");
		JLabel PN_Search00Label = B100_FrameParts.JLabelSet(0,0,150,20,"配車対象_表示絞込条件",11,0);
		PN_Search00.add(PN_Search00Label);
		
		JPanel PN_Search01 = B100_FrameParts.JPanelSet(10,40,1260, 50,"White");
		JLabel PN_Search01Label = B100_FrameParts.JLabelSet(0,0,200,20,"配車対象_絞込条件",11,0);
		PN_Search01.add(PN_Search01Label);
		
		JPanel PN_Search02 = B100_FrameParts.JPanelSet(10,40,1260, 50,"White");
		
		String[] HdTabName 	= {"Main","県絞込条件","設定コースで探す"};
		JPanel[] HdSetPN		= {PN_Search00,PN_Search01,PN_Search02};
		JTabbedPane HdTabPaneSet	= B100_FrameParts.TabPaneSet(10,20,1260,75,HdTabName,HdSetPN,"");
		
		main_fm.add(HdTabPaneSet);
		
		JLabel LB_SearchPlandate	= B100_FrameParts.JLabelSet(150,  2,100,20,"出荷予定日:"			,10,1);
		JLabel LB_SearchWhCd		= B100_FrameParts.JLabelSet(320,  2,100,20,"出荷倉庫:"				,10,1);
		JLabel LB_SearchClGpCD		= B100_FrameParts.JLabelSet(670,  2,100,20,"荷主グループ:"			,10,1);
		
		JLabel LB_UseCoueseGlp		= B100_FrameParts.JLabelSet(320, 25,100,20,"利用コースグループ:"	,10,1);
		
		final JFormattedTextField TB_SearchPlandate	= B100_FrameParts.JFormattedTextFieldSet(	250,  2, 70,20,TgtPlandate	,11,0,"YYYY/MM/DD");
		final JComboBox TB_SearchWhCd				= B100_FrameParts.JComboBoxSet(				420,  2,250,20,B100_DefaultVariable.WhList[0],11);
		final JComboBox TB_SearchClGpCD				= B100_FrameParts.JComboBoxSet(				770,  2,250,20,B100_DefaultVariable.SearchClGpList[0],11);
		
		final JComboBox TB_UseCoueseGlp				= B100_FrameParts.JComboBoxSet(				420, 25,250,20,SelectCoueseGlp[0],11);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.WhList[1],TgtWhCd,true));
		TB_SearchClGpCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClGpList[1],TgtClGpCD,true));
		
		TB_SearchPlandate.setEnabled(false);
		TB_SearchWhCd.setEnabled(false);
		TB_SearchClGpCD.setEnabled(false);
		
		PN_Search00.add(LB_SearchPlandate);
		PN_Search00.add(LB_SearchWhCd);
		PN_Search00.add(LB_SearchClGpCD);
		
		PN_Search00.add(LB_UseCoueseGlp);
		
		PN_Search00.add(TB_SearchPlandate);
		PN_Search00.add(TB_SearchWhCd);
		PN_Search00.add(TB_SearchClGpCD);
		
		PN_Search00.add(TB_UseCoueseGlp);
		
		JLabel LB_PrefecuturesSelect01		= B100_FrameParts.JLabelSet(  0,25,100,20,"対象県01:"		,11,1);
		JLabel LB_PrefecuturesSelect02		= B100_FrameParts.JLabelSet(250,25,100,20,"対象県02:"		,11,1);
		JLabel LB_PrefecuturesSelect03		= B100_FrameParts.JLabelSet(500,25,100,20,"対象県03:"		,11,1);
		JLabel LB_PrefecuturesSelect04		= B100_FrameParts.JLabelSet(750,25,100,20,"対象県04:"		,11,1);
		JLabel LB_PrefecuturesSelect05		= B100_FrameParts.JLabelSet(1000,25,100,20,"対象県05:"		,11,1);
		
		final JComboBox TB_PrefecuturesSelect01		= B100_FrameParts.JComboBoxSet(				100,25,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect02		= B100_FrameParts.JComboBoxSet(				350,25,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect03		= B100_FrameParts.JComboBoxSet(				600,25,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect04		= B100_FrameParts.JComboBoxSet(				850,25,150,20,PrefecuturesSelectList[0],11);
		final JComboBox TB_PrefecuturesSelect05		= B100_FrameParts.JComboBoxSet(				1100,25,150,20,PrefecuturesSelectList[0],11);
		
		TB_PrefecuturesSelect01.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(PrefecuturesSelectList[1],TgtPrefecuturesSelect01,true));
		TB_PrefecuturesSelect02.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(PrefecuturesSelectList[1],TgtPrefecuturesSelect02,true));
		TB_PrefecuturesSelect03.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(PrefecuturesSelectList[1],TgtPrefecuturesSelect03,true));
		TB_PrefecuturesSelect04.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(PrefecuturesSelectList[1],TgtPrefecuturesSelect04,true));
		TB_PrefecuturesSelect05.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(PrefecuturesSelectList[1],TgtPrefecuturesSelect05,true));
		
		PN_Search01.add(LB_PrefecuturesSelect01);
		PN_Search01.add(LB_PrefecuturesSelect02);
		PN_Search01.add(LB_PrefecuturesSelect03);
		PN_Search01.add(LB_PrefecuturesSelect04);
		PN_Search01.add(LB_PrefecuturesSelect05);
		
		PN_Search01.add(TB_PrefecuturesSelect01);
		PN_Search01.add(TB_PrefecuturesSelect02);
		PN_Search01.add(TB_PrefecuturesSelect03);
		PN_Search01.add(TB_PrefecuturesSelect04);
		PN_Search01.add(TB_PrefecuturesSelect05);
		
		TB_PrefecuturesSelect01.setEnabled(false);
		TB_PrefecuturesSelect02.setEnabled(false);
		TB_PrefecuturesSelect03.setEnabled(false);
		TB_PrefecuturesSelect04.setEnabled(false);
		TB_PrefecuturesSelect05.setEnabled(false);
		
		JLabel LB_SelectCourseGlpCd	= B100_FrameParts.JLabelSet(  0, 2,100,20,"コースGlp:"	,11,1);
		JLabel LB_SelectCourseCd	= B100_FrameParts.JLabelSet(  0,25,100,20,"コースCD:"			,11,1);
		JLabel LB_SelectCourseEda	= B100_FrameParts.JLabelSet(200,25,60,20,"枝番:"				,11,1);
		
		final JComboBox TB_SelectCourseGlpCd			= B100_FrameParts.JComboBoxSet(				100,  2,250,20,SelectCoueseGlp[0],11);
		final JTextField TB_SelectCourseCd				= B100_FrameParts.JTextFieldSet(				100, 25,100,20,""	,11,0);
		final JFormattedTextField TB_SelectCourseEda	= B100_FrameParts.JFormattedTextFieldSet(	260, 25, 40,20,"0"	,11,0,"####");
		
		//指定コース一括選択ボタン
		JButton SelectCourseBtn = B100_FrameParts.BtnSet(	310,25,100,20,"を選択する"	,10);
		
		PN_Search02.add(LB_SelectCourseGlpCd);
		PN_Search02.add(LB_SelectCourseCd);
		PN_Search02.add(LB_SelectCourseEda);
		
		PN_Search02.add(TB_SelectCourseGlpCd);
		PN_Search02.add(TB_SelectCourseCd);
		PN_Search02.add(TB_SelectCourseEda);
		
		PN_Search02.add(SelectCourseBtn);
		
		//自動配車ボタン
		JButton AutomaticDispatchBtn = B100_FrameParts.BtnSet(	950,25,130,20,"自動仕訳"	,10);
		PN_Search00.add(AutomaticDispatchBtn);
		
		//JISCD仕訳ボタン
		JButton JISDispatchBtn = B100_FrameParts.BtnSet(1100,25,130,20,"市区町村仕訳"	,10);
		PN_Search00.add(JISDispatchBtn);
		
		//未設定コース表示
		JButton NonSetCourseAddBtn = B100_FrameParts.BtnSet(1100, 2,130,20,"未割付コース表示"	,9);
		PN_Search00.add(NonSetCourseAddBtn);
		
		final JCheckBox AutomaticDispatchAll	= B100_FrameParts.JCheckBoxSet(680,25,250,20,"コース設定済みも自動配車で上書き",11);
		PN_Search00.add(AutomaticDispatchAll);
		
		
		final JCheckBox AnySelectMode	= B100_FrameParts.JCheckBoxSet(0,25,150,20,"複数選択モード",11);
		PN_Search00.add(AnySelectMode);
		
		final JCheckBox AllSelect		= B100_FrameParts.JCheckBoxSet(160,25,150,20,"全件選択",11);
		PN_Search00.add(AllSelect);
		
		Object[][] OkuriHdRt 	= OkuriHdRt(TgtPlandate,TgtWhCd,null);
		Object[][] RtOkuriHdRt	= T100_OkuriHdRt.RtOkuriHdRt();
		
		final Object[][] SetData = new Object[OkuriHdRt.length][RtOkuriHdRt.length+7];
		
		for(int i01=0;i01<OkuriHdRt.length;i01++) {
			for(int i02=0;i02<OkuriHdRt[i01].length;i02++) {
				SetData[i01][i02]	= OkuriHdRt[i01][i02];
			}
			
			SetData[i01][ColSourceSetKey]	= 0;
			SetData[i01][ColSourceSetCourseGpCd]		= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColCourseGpCd];
			SetData[i01][ColSourceSetCourseCD]		= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColCourseCD];
			SetData[i01][ColSourceSetCourseCDEda]	= (int)OkuriHdRt[i01][T100_OkuriHdRt.ColCourseCDEda];
			SetData[i01][ColSourceSetCourseGpName]	= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColCourseGpName];
			SetData[i01][ColSourceSetCourseName]		= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColCourseName	];
			SetData[i01][ColSourceSetCourseTgt]		= false;
		}
		
		Object[][] TgtData		= TgtDataCreate(SetData,TgtClGpCD
									,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05);
		Object[][] CourseData	= CourseDataCreate(SetData);
		
		Object[][] RtAssortSetMainTgtData=RtAssortSetMainTgtData();
		String[] columnNames01 = new String[RtAssortSetMainTgtData.length];
		for(int i=0;i<RtAssortSetMainTgtData.length;i++) {
			columnNames01[(int)RtAssortSetMainTgtData[i][1]] = ""+RtAssortSetMainTgtData[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgtA = new int[3];
		B100_TableControl.RenewTgtA[0] = ColTgtFg;
		B100_TableControl.RenewTgtA[1] = ColTgtSetCourseCd;
		B100_TableControl.RenewTgtA[2] = ColTgtSetCourseEda;

		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01A(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=1;i<RtAssortSetMainTgtData.length;i++) {
			boolean RenewTgtFg = false;
			int SetCol = (int)RtAssortSetMainTgtData[i][1];
			for(int i01=0;i01<B100_TableControl.RenewTgtA.length;i01++) {
				if(B100_TableControl.RenewTgtA[i01]==SetCol) {
					RenewTgtFg = true;
				}
			}
			if(RenewTgtFg) {
				if("int".equals((String)RtAssortSetMainTgtData[i][2])||"float".equals((String)RtAssortSetMainTgtData[i][2])) {
					column = columnModel01.getColumn(SetCol);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRendererEntry());
				}else {
					column = columnModel01.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRendererEntry());
				}
			
			}else {
				if("int".equals((String)RtAssortSetMainTgtData[i][2])||"float".equals((String)RtAssortSetMainTgtData[i][2])) {
					column = columnModel01.getColumn(SetCol);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
				}else {
					column = columnModel01.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
				}
			}
			
		}
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,100,810,400,tb01);
		main_fm.add(scpn01);
		
		
		Object[][] RtAssortSetTgtDataMs=RtAssortSetTgtDataMs();
		
		String[] columnNamesTgtDataMs = new String[RtAssortSetTgtDataMs.length];
		for(int i=0;i<RtAssortSetTgtDataMs.length;i++) {
			columnNamesTgtDataMs[(int)RtAssortSetTgtDataMs[i][1]] = ""+RtAssortSetTgtDataMs[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgtB = new int[3];
		B100_TableControl.RenewTgtB[0] = ColTgtMsFg;
		B100_TableControl.RenewTgtB[1] = ColTgtMsCourseCD;
		B100_TableControl.RenewTgtB[2] = ColTgtMsCourseCDEda;

		final DefaultTableModel TgtDataMsFmTableModel = new B100_TableControl.MyTableModel01B(columnNamesTgtDataMs,0);
		
		final JTable tbTgtDataMs = new JTable(TgtDataMsFmTableModel);
		tbTgtDataMs.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbTgtDataMs.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbTgtDataMs.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelTgtDataMs
		= (DefaultTableColumnModel)tbTgtDataMs.getColumnModel();
		
		//列幅初期設定 表示位置設定
		column = null;
		
		column = columnModelTgtDataMs.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=1;i<RtAssortSetTgtDataMs.length;i++) {
			boolean RenewTgtFg = false;
			int SetCol = (int)RtAssortSetTgtDataMs[i][1];
			for(int i01=0;i01<B100_TableControl.RenewTgtB.length;i01++) {
				if(B100_TableControl.RenewTgtB[i01]==SetCol) {
					RenewTgtFg = true;
				}
			}
			if(RenewTgtFg) {
				if("int".equals((String)RtAssortSetTgtDataMs[i][2])||"float".equals((String)RtAssortSetTgtDataMs[i][2])) {
					column = columnModelTgtDataMs.getColumn(SetCol);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRendererEntry());
				}else {
					column = columnModelTgtDataMs.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRendererEntry());
				}
			}else {
				if("int".equals((String)RtAssortSetTgtDataMs[i][2])||"float".equals((String)RtAssortSetTgtDataMs[i][2])) {
					column = columnModelTgtDataMs.getColumn(SetCol);	column.setPreferredWidth( 70*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
				}else {
					column = columnModelTgtDataMs.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
				}
			}
		}
		//スクロール用設定
		JScrollPane scpnTgtDataMs = B100_FrameParts.JScrollPaneSet(10,510,810,175,tbTgtDataMs);
		main_fm.add(scpnTgtDataMs);

		Object[][] RtCourseList	= RtCourseList();
		
		String[] columnNamesCourseList = new String[RtCourseList.length];
		for(int i=0;i<RtCourseList.length;i++) {
			columnNamesCourseList[(int)RtCourseList[i][1]] = ""+RtCourseList[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgtC = new int[1];
		B100_TableControl.RenewTgtC[0] = ColCourseListFg;

		final DefaultTableModel CourseListFmTableModel = new B100_TableControl.MyTableModel01C(columnNamesCourseList,0);
		
		final JTable tbCourseList = new JTable(CourseListFmTableModel);
		tbCourseList.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbCourseList.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbCourseList.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelCourseList
		= (DefaultTableColumnModel)tbCourseList.getColumnModel();
		
		//列幅初期設定 表示位置設定
		column = null;
		
		column = columnModelCourseList.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=1;i<RtCourseList.length;i++) {
			boolean RenewTgtFg = false;
			int SetCol = (int)RtCourseList[i][1];
			for(int i01=0;i01<B100_TableControl.RenewTgtC.length;i01++) {
				if(B100_TableControl.RenewTgtC[i01]==SetCol) {
					RenewTgtFg = true;
				}
			}
			if(RenewTgtFg) {
				if("int".equals((String)RtCourseList[i][2])||"float".equals((String)RtCourseList[i][2])) {
					column = columnModelCourseList.getColumn(SetCol);	column.setPreferredWidth( 40*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRendererEntry());
				}else {
					column = columnModelCourseList.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRendererEntry());
				}
			}else {
				if("int".equals((String)RtCourseList[i][2])||"float".equals((String)RtCourseList[i][2])) {
					column = columnModelCourseList.getColumn(SetCol);	column.setPreferredWidth( 60*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
				}else {
					column = columnModelCourseList.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
				}
			}
		}
		//スクロール用設定
		JScrollPane scpnCourseList = B100_FrameParts.JScrollPaneSet(830,100,430,400,tbCourseList);
		main_fm.add(scpnCourseList);
		
		
		for(int i=0;i<TgtData.length;i++) {
			MainFmTableModel.addRow(TgtData[i]);
		}
		if(0<TgtData.length) {
			B100_TableControl.AddSortON(tb01,MainFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
		}
		
		for(int i=0;i<CourseData.length;i++) {
			CourseListFmTableModel.addRow(CourseData[i]);
		}
		if(0<CourseData.length) {
			B100_TableControl.AddSortON(tbCourseList,CourseListFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tbCourseList,CourseListFmTableModel);
		}
		
		//伝票制御パネル
		JPanel PN_MsControl = B100_FrameParts.JPanelSet(10,690,810, 50,"White");
		JLabel PN_MsControlLabel	= B100_FrameParts.JLabelSet(  0,0,150,20,"伝票単位設定制御",11,0);
		JLabel PN_MsControlLabel2	= B100_FrameParts.JLabelSet(400,0,200,20,"※伝票毎設定反映押すまで設定反映しません",10,0);
		
		PN_MsControl.add(PN_MsControlLabel);
		PN_MsControl.add(PN_MsControlLabel2);
		
		JLabel LB_MsControlWeight			= B100_FrameParts.JLabelSet(	600,  0,100,20,"選択総重量:",11,1);
		final JLabel TB_MsControlWeight		= B100_FrameParts.JLabelSet(	700,  0,100,20,"0"	,12,1);
		
		PN_MsControl.add(LB_MsControlWeight);
		PN_MsControl.add(TB_MsControlWeight);
		
		final JCheckBox MsAnySelectMode	= B100_FrameParts.JCheckBoxSet(150,0,150,20,"複数選択モード",11);
		PN_MsControl.add(MsAnySelectMode);
		
		final JCheckBox MsAllSelect		= B100_FrameParts.JCheckBoxSet(300,0,100,20,"全件選択",11);
		PN_MsControl.add(MsAllSelect);
		
		JLabel LB_MsMsg						= B100_FrameParts.JLabelSet( 					150, 25,150,20,"チェック行に　コース：",10,1);
		final JTextField  TB_MsCourse		= B100_FrameParts.JTextFieldSet( 				300, 25,100,20,"",11,0);//設定コース
		JLabel LB_MsMsg2					= B100_FrameParts.JLabelSet( 					400, 25, 40,20,"枝番：",10,1);
		final JFormattedTextField TB_MsEa	= B100_FrameParts.JFormattedTextFieldSet(	440, 25, 50,20,"0",11,1,"####");
		JButton MsEntryBtn = B100_FrameParts.BtnSet(										500, 25,100,20,"を設定する"	,10);
		
		PN_MsControl.add(LB_MsMsg);
		PN_MsControl.add(TB_MsCourse);
		PN_MsControl.add(LB_MsMsg2);
		PN_MsControl.add(TB_MsEa);
		PN_MsControl.add(MsEntryBtn);
		
        //送り状情報参照ボタン
		JButton OkuriViewBtn = B100_FrameParts.BtnSet(				 10,25,100,20,"詳細情報"	,10);
		PN_MsControl.add(OkuriViewBtn);
		
		 //送り状単位反映ボタン
		JButton OkuriEntryBtn = B100_FrameParts.BtnSet(			680,25,120,20,"伝票毎設定反映"	,10);
		PN_MsControl.add(OkuriEntryBtn);
		
		main_fm.add(PN_MsControl);
		
		//コース制御パネル
		JPanel PN_CourseControl = B100_FrameParts.JPanelSet(830,510,430,175,"White");
		JLabel PN_CourseControlLabel	= B100_FrameParts.JLabelSet(  0,0,400,20,"コース設定制御　当該倉庫出荷分全部が対象です",11,0);
		PN_CourseControl.add(PN_CourseControlLabel);
		
        //コース内訳参照ボタン
		JButton CourseViewBtn = B100_FrameParts.BtnSet(				 10,25,100,20,"内訳情報"	,10);
		PN_CourseControl.add(CourseViewBtn);
		
		main_fm.add(PN_CourseControl);
		
		CourseMsViewMode = false;
		
		final JFrame CourseMsView_fm = B100_FrameParts.FrameCreate(x+10,y+10,1200,800,"Corgi00一時配車（コース設定）　WT100_AssortSet_00_Main","HS");
		JLabel CourseMsViewUserinfo = B100_FrameParts.UserInfo();
		JButton CourseMsViewExit_btn = B100_FrameParts.ExitBtn();
		
		CourseMsView_fm.add(CourseMsViewUserinfo);
		CourseMsView_fm.add(CourseMsViewExit_btn);
		
		//コース内訳情報パネル
		JPanel PN_CourseMs = B100_FrameParts.JPanelSet(10,45,1160,50,"White");
		
		CourseMsView_fm.add(PN_CourseMs);
		JLabel LB_CourseMsCourseCd		= B100_FrameParts.JLabelSet( 	  0,  2,100,20,"コースCD："			,10,1);
		JLabel LB_CourseMsCourseName	= B100_FrameParts.JLabelSet( 	  0, 27,100,20,"コース名："			,10,1);
		JLabel LB_CourseMsCourseGpCd	= B100_FrameParts.JLabelSet( 	300,  2,150,20,"コースグループCD："	,10,1);
		JLabel LB_CourseMsCourseGpName	= B100_FrameParts.JLabelSet( 	300, 27,150,20,"コースグループ名："	,10,1);
		JLabel LB_CourseMsCourseCDEda	= B100_FrameParts.JLabelSet( 	650,  2,100,20,"コース枝番："		,10,1);
		
		final JTextField  TB_CourseMsCourseCd				= B100_FrameParts.JTextFieldSet( 				100,  2,100,20,"",11,0);
		final JTextField  TB_CourseMsCourseName				= B100_FrameParts.JTextFieldSet( 				100, 27,200,20,"",11,0);
		final JTextField  TB_CourseMsCourseGpCd				= B100_FrameParts.JTextFieldSet( 				450,  2,100,20,"",11,0);
		final JTextField  TB_CourseMsCourseGpName			= B100_FrameParts.JTextFieldSet( 				450, 27,200,20,"",11,0);
		final JFormattedTextField TB_CourseMsCourseCDEda	= B100_FrameParts.JFormattedTextFieldSet(	750,  2, 50,20,"0",11,1,"####");
		
		TB_CourseMsCourseCd.setEnabled(false);
		TB_CourseMsCourseName.setEnabled(false);
		TB_CourseMsCourseGpCd.setEnabled(false);
		TB_CourseMsCourseGpName.setEnabled(false);
		TB_CourseMsCourseCDEda.setEnabled(false);
		
		PN_CourseMs.add(LB_CourseMsCourseCd);
		PN_CourseMs.add(LB_CourseMsCourseName);
		PN_CourseMs.add(LB_CourseMsCourseGpCd);
		PN_CourseMs.add(LB_CourseMsCourseGpName);
		PN_CourseMs.add(LB_CourseMsCourseCDEda);
		
		PN_CourseMs.add(TB_CourseMsCourseCd);
		PN_CourseMs.add(TB_CourseMsCourseName);
		PN_CourseMs.add(TB_CourseMsCourseGpCd);
		PN_CourseMs.add(TB_CourseMsCourseGpName);
		PN_CourseMs.add(TB_CourseMsCourseCDEda);

		
		Object[][] RtCourseMs	=RtCourseMs();
		
		String[] columnNamesCourseMs = new String[RtCourseMs.length];
		for(int i=0;i<RtCourseMs.length;i++) {
			columnNamesCourseMs[(int)RtCourseMs[i][1]] = ""+RtCourseMs[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgtD = new int[1];
		B100_TableControl.RenewTgtD[0] = ColCourseMsFg;

		final DefaultTableModel CourseMsFmTableModel = new B100_TableControl.MyTableModel01D(columnNamesCourseMs,0);
		
		final JTable tbCourseMs = new JTable(CourseMsFmTableModel);
		tbCourseMs.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbCourseMs.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbCourseMs.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelCourseMs
		= (DefaultTableColumnModel)tbCourseMs.getColumnModel();
		
		//列幅初期設定 表示位置設定
		column = null;
		
		column = columnModelCourseMs.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=1;i<RtCourseMs.length;i++) {
			boolean RenewTgtFg = false;
			int SetCol = (int)RtCourseMs[i][1];
			for(int i01=0;i01<B100_TableControl.RenewTgtC.length;i01++) {
				if(B100_TableControl.RenewTgtC[i01]==SetCol) {
					RenewTgtFg = true;
				}
			}
			if(RenewTgtFg) {
				if("int".equals((String)RtCourseMs[i][2])||"float".equals((String)RtCourseMs[i][2])) {
					column = columnModelCourseMs.getColumn(SetCol);	column.setPreferredWidth( 40*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRendererEntry());
				}else {
					column = columnModelCourseMs.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRendererEntry());
				}
			}else {
				if("int".equals((String)RtCourseMs[i][2])||"float".equals((String)RtCourseMs[i][2])) {
					column = columnModelCourseMs.getColumn(SetCol);	column.setPreferredWidth( 60*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
				}else {
					column = columnModelCourseMs.getColumn(SetCol);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
				}
			}
		}
		//スクロール用設定
		JScrollPane scpnCourseMs = B100_FrameParts.JScrollPaneSet(10,100,1160,500,tbCourseMs);
		CourseMsView_fm.add(scpnCourseMs);

		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//未設定コース表示押下時の挙動
		NonSetCourseAddBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = CourseListFmTableModel.getRowCount();
					final ArrayList<String>	ViewCourseGlpCd		= new ArrayList<String>();
					final ArrayList<String>	ViewCourseCd		= new ArrayList<String>();
					for(int i=0;i<RowCount;i++) {
						ViewCourseGlpCd.add(B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseGpCd)));
						ViewCourseCd.add(B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseCd)));
					}
					
					for(int i=0;i<SelectCourse_CourseGlpCd.size();i++) {
						boolean UnHitFg = true;
						for(int i01=0;i01<ViewCourseGlpCd.size();i01++) {
							if(SelectCourse_CourseGlpCd.get(i).equals(ViewCourseGlpCd.get(i01))
									&& SelectCourse_CourseCd.get(i).equals(ViewCourseCd.get(i01))
									) {
								UnHitFg = false;
							}
						}
						
						if(UnHitFg) {
							Object[] SetOb = new Object[RtCourseList().length];
							SetOb[ColCourseListFg]				= false;
							SetOb[ColCourseListCourseName]		= ""+SelectCourse_CourseName.get(i);
							SetOb[ColCourseListCourseCDEda]		= "0";
							SetOb[ColCourseListDelicount]		= "0";
							SetOb[ColCourseListOrdercount]		= "0";
							SetOb[ColCourseListWeight]			= "0.00";
							SetOb[ColCourseListSize]				= "0.00";
							SetOb[ColCourseListQty]				= "0";
							SetOb[ColCourseListCourseGpCd]		= ""+SelectCourse_CourseGlpCd.get(i);
							SetOb[ColCourseListCourseGpName]	= ""+SelectCourse_CourseGlpName.get(i);
							SetOb[ColCourseListCourseCd]			= ""+SelectCourse_CourseCd.get(i);
							
							CourseListFmTableModel.addRow(SetOb);
						}
					}
					
					RenewFg = true;
				}
			}
		});
		

		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int EntryCount = 0;
					//現時点の送り状情報取得用
					ArrayList<String> SearchOkuriNo	= new ArrayList<String>();
					String SearchPlandate	= TB_SearchPlandate.getText();
					String SearchWhCd		= B100_DefaultVariable.WhList[1][TB_SearchWhCd.getSelectedIndex()];
					String SearchClGpCD		= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					String TgtPrefecuturesSelect01	= PrefecuturesSelectList[1][TB_PrefecuturesSelect01.getSelectedIndex()];
					String TgtPrefecuturesSelect02	= PrefecuturesSelectList[1][TB_PrefecuturesSelect02.getSelectedIndex()];
					String TgtPrefecuturesSelect03	= PrefecuturesSelectList[1][TB_PrefecuturesSelect03.getSelectedIndex()];
					String TgtPrefecuturesSelect04	= PrefecuturesSelectList[1][TB_PrefecuturesSelect04.getSelectedIndex()];
					String TgtPrefecuturesSelect05	= PrefecuturesSelectList[1][TB_PrefecuturesSelect05.getSelectedIndex()];
					
					for(int i=0;i<SetData.length;i++) {
						String TgtClCd					= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColClCd]);					//荷主コード
						String TgtInvoiceWhCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColInvoiceWhCd]);			//倉庫コード
						String TgtOkuriNo				= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColOkuriNo]);				//送り状番号
						
						String BeforeCourseGpCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpCd]);			//コースグループコード
						String BeforeCourseCD			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseCD]);				//一次配車コースコード
						int BeforeCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][T100_OkuriHdRt.ColCourseCDEda]);			//一次配車コースコード枝番
						String BeforeCourseGpName		= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpName]);			//コースグループ名
						String BeforeCourseName			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseName	]);			//一次配車コース名
						
						
						String AfterCourseGpCd			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpCd]);
						String AfterCourseCD			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseCD]);
						int AfterCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);
						String AfterCourseGpName		= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpName]);
						String AfterCourseName			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseName]);
						boolean AfterCourseTgt			= (boolean)SetData[i][ColSourceSetCourseTgt];
						
						if(BeforeCourseGpCd.equals(AfterCourseGpCd)
								&&BeforeCourseCD.equals(AfterCourseCD)
								&&BeforeCourseCDEda==AfterCourseCDEda
								) {
							
						}else {
							SearchOkuriNo.add(TgtOkuriNo);
							
							EntryCount	= EntryCount+1;
						}
					}
					
					Object[][] OkuriHdRt 	= OkuriHdRt(SearchPlandate,SearchWhCd,null);
					
					
					//現在の値と比較エラーがあればエラーテキスト出力の上で現在の値で再度表示
					ArrayList<String>	ErrMsg	= new ArrayList<String>();
					
					for(int i=0;i<SetData.length;i++) {
						String TgtClCd					= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColClCd]);					//荷主コード
						String TgtInvoiceWhCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColInvoiceWhCd]);			//倉庫コード
						String TgtOkuriNo				= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColOkuriNo]);				//送り状番号
						int TgtStatus					= (int)SetData[i][T100_OkuriHdRt.ColStatus];											//状況
						String TgtDeliName01			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColDeliName01]);			//荷届先名01
						
						String BeforeCourseGpCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpCd]);			//コースグループコード
						String BeforeCourseCD			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseCD]);				//一次配車コースコード
						int BeforeCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][T100_OkuriHdRt.ColCourseCDEda]);			//一次配車コースコード枝番
						String BeforeCourseGpName		= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpName]);			//コースグループ名
						String BeforeCourseName			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseName]);			//一次配車コース名
						
						
						String AfterCourseGpCd			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpCd]);
						String AfterCourseCD			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseCD]);
						int AfterCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);
						String AfterCourseGpName		= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpName]);
						String AfterCourseName			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseName]);
						boolean AfterCourseTgt			= (boolean)SetData[i][ColSourceSetCourseTgt];

						if(BeforeCourseGpCd.equals(AfterCourseGpCd)
								&&BeforeCourseCD.equals(AfterCourseCD)
								&&BeforeCourseCDEda==AfterCourseCDEda
								) {
							
						}else {
							boolean UnHitFg	= true;
							for(int i01=0;i01<OkuriHdRt.length;i++) {
								String NowClCd					= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColClCd]);					//荷主コード
								String NowInvoiceWhCd			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColInvoiceWhCd]);		//倉庫コード
								String NowOkuriNo				= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColOkuriNo]);				//送り状番号
								
								int NowStatus					= (int)OkuriHdRt[i][T100_OkuriHdRt.ColStatus];											//状況
								String NowDeliName01			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColDeliName01]);			//荷届先名01
								
								String NowCourseGpCd			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColCourseGpCd]);			//コースグループコード
								String NowCourseCD				= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColCourseCD]);			//一次配車コースコード
								int NowCourseCDEda				= B100_TextControl.TextToInt(""+OkuriHdRt[i][T100_OkuriHdRt.ColCourseCDEda]);		//一次配車コースコード枝番
								String NowCourseGpName			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColCourseGpName]);		//コースグループ名
								String NowCourseName			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColCourseName]);			//一次配車コース名
								
								String NowUpdateUser			= B100_TextControl.Trim((String)OkuriHdRt[i][T100_OkuriHdRt.ColUpdateUser]);			//更新者
								
								if(TgtClCd.equals(NowClCd)
										&& TgtInvoiceWhCd.equals(NowInvoiceWhCd)
										&& TgtOkuriNo.equals(NowOkuriNo)
										) {
									
									if(0!=NowStatus) {
										//検討開始時点から運送状況ステータスが進んでいれば更新禁止
										ErrMsg.add("送り状NO("+TgtOkuriNo+")"+TgtDeliName01+"はコース割りつけ対象じゃなくなってるね。コース割付禁止にするので確認してね。");
										SetData[i][T100_OkuriHdRt.ColStatus]			= 1;
										
										SetData[i][T100_OkuriHdRt.ColCourseGpCd]		= NowCourseGpCd;
										SetData[i][T100_OkuriHdRt.ColCourseCD]			= NowCourseCD;
										SetData[i][T100_OkuriHdRt.ColCourseCDEda]		= NowCourseCDEda;
										SetData[i][T100_OkuriHdRt.ColCourseGpName]	= NowCourseGpName;
										SetData[i][T100_OkuriHdRt.ColCourseName]		= NowCourseName;
										
										SetData[i][ColSourceSetCourseGpCd]			= NowCourseGpCd;
										SetData[i][ColSourceSetCourseCD]				= NowCourseCD;
										SetData[i][ColSourceSetCourseCDEda]			= NowCourseCDEda;
										SetData[i][ColSourceSetCourseGpName]		= NowCourseGpName;
										SetData[i][ColSourceSetCourseName]			= NowCourseName;
									}else {
										boolean ErrFg = true;
										
										if(BeforeCourseGpCd.equals(NowCourseGpCd) && BeforeCourseCD.equals(NowCourseCD) && BeforeCourseCDEda==NowCourseCDEda) {
											//検討開始時点とコース割り当て設定が変わっていなければ更新してよい
											ErrFg	= false;
										}else if(AfterCourseGpCd.equals(NowCourseGpCd) && AfterCourseCD.equals(NowCourseCD) && AfterCourseCDEda==NowCourseCDEda) {
											//検討開始時点とコース割り当て設定が変わっているが同じ割り当てに設定するなら更新してよい（更新しなくても結果は同じだが上書きする）
											ErrFg	= false;
										}
										if(ErrFg) {
											ErrMsg.add("送り状NO("+TgtOkuriNo+")"+TgtDeliName01+"は誰か("+NowUpdateUser+"かな？)が"+NowCourseName+"の"+NowCourseCDEda+"便にコース割り付けしてます。誰かが設定した値にするので確認してね。");
											SetData[i][T100_OkuriHdRt.ColCourseGpCd]		= NowCourseGpCd;
											SetData[i][T100_OkuriHdRt.ColCourseCD]			= NowCourseCD;
											SetData[i][T100_OkuriHdRt.ColCourseCDEda]		= NowCourseCDEda;
											SetData[i][T100_OkuriHdRt.ColCourseGpName]	= NowCourseGpName;
											SetData[i][T100_OkuriHdRt.ColCourseName]		= NowCourseName;
											
											SetData[i][ColSourceSetCourseGpCd]			= NowCourseGpCd;
											SetData[i][ColSourceSetCourseCD]				= NowCourseCD;
											SetData[i][ColSourceSetCourseCDEda]			= NowCourseCDEda;
											SetData[i][ColSourceSetCourseGpName]		= NowCourseGpName;
											SetData[i][ColSourceSetCourseName]			= NowCourseName;
										}
									}
									
									UnHitFg	= false;
									i01=OkuriHdRt.length+1;
								}
								
							}
							if(UnHitFg) {
								ErrMsg.add("送り状NO("+TgtOkuriNo+")"+TgtDeliName01+"の現在の送り状情報が取得できませんでした。削除したかもう出発したかしてませんか。コース割付禁止にするので確認してね。");
								SetData[i][T100_OkuriHdRt.ColStatus]			= 1;
								
								SetData[i][T100_OkuriHdRt.ColCourseGpCd]		= "";
								SetData[i][T100_OkuriHdRt.ColCourseCD]			= "";
								SetData[i][T100_OkuriHdRt.ColCourseCDEda]		= 0;
								SetData[i][T100_OkuriHdRt.ColCourseGpName]	= "";
								SetData[i][T100_OkuriHdRt.ColCourseName]		= "";
								
								SetData[i][ColSourceSetCourseGpCd]			= "";
								SetData[i][ColSourceSetCourseCD]				= "";
								SetData[i][ColSourceSetCourseCDEda]			= 0;
								SetData[i][ColSourceSetCourseGpName]		= "";
								SetData[i][ColSourceSetCourseName]			= "";
							}
						}
					}
					
					if(null==ErrMsg||0==ErrMsg.size()) {
						if(0<EntryCount) {
							String[] CheckCourseGpCd	= new String[EntryCount];
							String[] CheckCourseCD		= new String[EntryCount];
							String[] CheckCourseCDEda	= new String[EntryCount];
							String[] CheckStatus		= new String[EntryCount];
							
							String[] Setcl_cd			= new String[EntryCount];
							String[] SetInvoiceWHCD		= new String[EntryCount];
							String[] SetOkuriNo			= new String[EntryCount];
							String[] SetCourseGpCd		= new String[EntryCount];
							String[] SetCourseCD		= new String[EntryCount];
							String[] SetCourseCDEda		= new String[EntryCount];
							String[] SetUpdateDate		= new String[EntryCount];
							String[] SetUpdateUser		= new String[EntryCount];
							String[] SetUpdatePG		= new String[EntryCount];
							
							String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
							EntryCount	= 0;
							for(int i=0;i<SetData.length;i++) {
								String TgtClCd					= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColClCd]);					//荷主コード
								String TgtInvoiceWhCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColInvoiceWhCd]);			//倉庫コード
								String TgtOkuriNo				= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColOkuriNo]);				//送り状番号
								int TgtStatus					= (int)SetData[i][T100_OkuriHdRt.ColStatus];											//状況
								
								String BeforeCourseGpCd			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpCd]);			//コースグループコード
								String BeforeCourseCD			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseCD]);				//一次配車コースコード
								int BeforeCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][T100_OkuriHdRt.ColCourseCDEda]);			//一次配車コースコード枝番
								String BeforeCourseGpName		= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseGpName]);			//コースグループ名
								String BeforeCourseName			= B100_TextControl.Trim((String)SetData[i][T100_OkuriHdRt.ColCourseName	]);			//一次配車コース名
								
								
								String AfterCourseGpCd			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpCd]);
								String AfterCourseCD			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseCD]);
								int AfterCourseCDEda			= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);
								String AfterCourseGpName		= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseGpName]);
								String AfterCourseName			= B100_TextControl.Trim((String)SetData[i][ColSourceSetCourseName]);
								boolean AfterCourseTgt			= (boolean)SetData[i][ColSourceSetCourseTgt];
								
								if(BeforeCourseGpCd.equals(AfterCourseGpCd)
										&&BeforeCourseCD.equals(AfterCourseCD)
										&&BeforeCourseCDEda==AfterCourseCDEda
										) {
									
								}else {
									CheckCourseGpCd[EntryCount]		= BeforeCourseGpCd;
									CheckCourseCD[EntryCount]		= BeforeCourseCD;
									CheckCourseCDEda[EntryCount]	= ""+BeforeCourseCDEda;
									CheckStatus[EntryCount]			= ""+TgtStatus;
									
									Setcl_cd[EntryCount]		= TgtClCd;
									SetInvoiceWHCD[EntryCount]	= TgtInvoiceWhCd;
									SetOkuriNo[EntryCount]		= TgtOkuriNo;
									SetCourseGpCd[EntryCount]	= AfterCourseGpCd;
									SetCourseCD[EntryCount]		= AfterCourseCD;
									SetCourseCDEda[EntryCount]	= ""+AfterCourseCDEda;
									SetUpdateDate[EntryCount]	= now_dtm;
									SetUpdateUser[EntryCount]	= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;
									SetUpdatePG[EntryCount]		= "WT100_AssortSet_00_Main";
									
									EntryCount	= EntryCount+1;
								}
							}
							
							String tgt_table = "KT0010_OKURI_HD";
							String TgtDB = "NYANKO";
							int non_msg_fg = 0;
							Object[][] EntryData	= {
										 {"cl_cd"		,"0"	,"1"	,"Key"	,Setcl_cd			}
										,{"InvoiceWHCD"	,"0"	,"1"	,"Key"	,SetInvoiceWHCD		}
										,{"OkuriNo"		,"0"	,"1"	,"Key"	,SetOkuriNo			}
										,{"CourseGpCd"	,"0"	,"0"	,"Key"	,CheckCourseGpCd	}
										,{"CourseCD"	,"0"	,"0"	,"Key"	,CheckCourseCD		}
										,{"CourseCDEda"	,"0"	,"0"	,"Key"	,CheckCourseCDEda	}
										,{"Status"		,"0"	,"0"	,"Key"	,CheckStatus		}
										,{"CourseGpCd"	,"0"	,"1"	,""		,SetCourseGpCd		}
										,{"CourseCD"	,"0"	,"1"	,""		,SetCourseCD		}
										,{"CourseCDEda"	,"0"	,"1"	,""		,SetCourseCDEda		}
										,{"UpdateDate"	,"0"	,"1"	,""		,SetUpdateDate		}
										,{"UpdateUser"	,"0"	,"1"	,""		,SetUpdateUser		}
										,{"UpdatePG"	,"0"	,"1"	,""		,SetUpdatePG		}
										};
							
							A100_InsertUpdateSQL.InsertUpdateSomeRecord(EntryData, tgt_table, TgtDB, non_msg_fg);
							
							((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
			            	((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).dispose();
			            	
			            	CourseMsView_fm.setVisible(false);
			            	CourseMsView_fm.dispose();
							
							SetX=main_fm.getX();
							SetY=main_fm.getY();
							
							main_fm.setVisible(false);
							main_fm.dispose();
							AssortSet(0,0);
						}else {
							JOptionPane.showMessageDialog(null, "特に何も登録しとらんね");
						}
					}else {
						//表示リフレッシュ
						ViewRefresh(SetData
								,MainFmTableModel
								,CourseListFmTableModel
								,TgtDataMsFmTableModel
								,tb01
								,tbCourseList
								,tbTgtDataMs
								,AllSelect,MsAllSelect,TB_MsCourse,TB_MsEa
								,((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame])
								,SearchClGpCD
								,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05
								);
						
						ErrView(ErrMsg);
					}
					RenewFg = true;
				}
			}
		});
		
		//指定コース一括選択ボタン押下時の挙動
		SelectCourseBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String TgtCoueseGlp			= B100_TextControl.Trim(SelectCoueseGlp[1][TB_SelectCourseGlpCd.getSelectedIndex()]);
					String TgtSelectCourseCd	= B100_TextControl.Trim(TB_SelectCourseCd.getText());
					int TgtSelectCourseEda		= B100_TextControl.TextToInt(TB_SelectCourseEda.getText());
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						String CheckCourseGpCd		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseGpCd));
						String CheckCourseCd		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseCd));
						int CheckCourseEda			= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseEda));
						String CheckStatus			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtStatus));
						int CheckTgtSeq				= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i, ColTgtSeq));
						String CheckCourseName		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseName));
						String CheckCourseGpName	= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseGpName));
						
						if(TgtCoueseGlp.equals(CheckCourseGpCd)
								&& TgtSelectCourseCd.equals(CheckCourseCd)
								&& TgtSelectCourseEda==CheckCourseEda
								) {
							MainFmTableModel.setValueAt(true,i,ColTgtMsFg);
						}else {
							MainFmTableModel.setValueAt(false,i,ColTgtMsFg);
						}
					}
					AnySelectMode.setSelected(true);
					AllSelect.setSelected(false);
					
					TgtDataMsFmTableModelRefresh(SetData
							,MainFmTableModel,TgtDataMsFmTableModel
							,tbTgtDataMs
							,TB_MsControlWeight,MsAnySelectMode,MsAllSelect);
					
					RenewFg = true;
				}
			}
		});
		
		
		
		//コース内訳参照ボタン押下時の挙動
		CourseViewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					if(CourseMsViewMode) {
						CourseMsView_fm.setVisible(false);
						CourseMsViewMode	= false;
					}else {
						CourseMsView_fm.setVisible(true);
						CourseMsViewMode	= true;
					}
					
					RenewFg = true;
				}
			}
		});
		
		CourseMsViewExit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					CourseMsView_fm.setVisible(false);
					RenewFg = true;
				}
			}
		});
		
		//送り状単位反映ボタン押下時の挙動
		OkuriEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					int RowCount = TgtDataMsFmTableModel.getRowCount();
					
					//SetDataに反映
					for(int i=0;i<RowCount;i++) {

						String GetInvoiceWhCd	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsInvoiceWhCd));
						String GetClCd			= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsClCd));
						String GetOkuriNo		= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsOkuriNo));
						
						int GetMsSeq			= B100_TextControl.TextToInt(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsSeq));
						String GetCourseGpCd	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseGpCd));
						String GetMsCourseCD	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseCD));
						int GetCourseCDEda		= B100_TextControl.TextToInt(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseCDEda));
						String GetCourseGpName	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseGpName));
						String GetCourseName	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseName));
						
						for(int i01=0;i01<SetData.length;i01++) {
							String SetDataClCd					= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColClCd];					//荷主コード
							String SetDataInvoiceWhCd			= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColInvoiceWhCd];			//倉庫コード
							String SetDataOkuriNo				= (String)OkuriHdRt[i01][T100_OkuriHdRt.ColOkuriNo];				//送り状番号
							
							if(GetInvoiceWhCd.equals(SetDataInvoiceWhCd)
									&& GetClCd.equals(SetDataClCd)
									&& GetOkuriNo.equals(SetDataOkuriNo)
									) {
								SetData[i01][ColSourceSetKey]				= 0;
								SetData[i01][ColSourceSetCourseGpCd]		= GetCourseGpCd;
								SetData[i01][ColSourceSetCourseCD]		= GetMsCourseCD;
								SetData[i01][ColSourceSetCourseCDEda]	= GetCourseCDEda;
								SetData[i01][ColSourceSetCourseGpName]	= GetCourseGpName;
								SetData[i01][ColSourceSetCourseName]		= GetCourseName;
								
								i01=SetData.length+1;
							}
						}
					}
					String TgtClGpCD	= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					String TgtPrefecuturesSelect01	= PrefecuturesSelectList[1][TB_PrefecuturesSelect01.getSelectedIndex()];
					String TgtPrefecuturesSelect02	= PrefecuturesSelectList[1][TB_PrefecuturesSelect02.getSelectedIndex()];
					String TgtPrefecuturesSelect03	= PrefecuturesSelectList[1][TB_PrefecuturesSelect03.getSelectedIndex()];
					String TgtPrefecuturesSelect04	= PrefecuturesSelectList[1][TB_PrefecuturesSelect04.getSelectedIndex()];
					String TgtPrefecuturesSelect05	= PrefecuturesSelectList[1][TB_PrefecuturesSelect05.getSelectedIndex()];
					//表示リフレッシュ
					ViewRefresh(SetData
							,MainFmTableModel
							,CourseListFmTableModel
							,TgtDataMsFmTableModel
							,tb01
							,tbCourseList
							,tbTgtDataMs
							,AllSelect,MsAllSelect,TB_MsCourse,TB_MsEa
							,((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame])
							,TgtClGpCD
							,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05
							);
					
					RenewFg = true;
				}
			}
		});
		
		//伝票一括コース設定押下時の挙動
		MsEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = TgtDataMsFmTableModel.getRowCount();
					String GetMsCourse	= B100_TextControl.Trim(TB_MsCourse.getText());
					int GetMsEda		= B100_TextControl.TextToInt(TB_MsEa.getText());
					boolean KickFg = false;
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)TgtDataMsFmTableModel.getValueAt(i, ColTgtMsFg)) {
							KickFg = true;
						}
					}
					
					if(KickFg) {
						KickFg	= false;
						if("".equals(GetMsCourse)) {
							int option = JOptionPane.showConfirmDialog(null, "コースコードが空白なんだけど\n"
									+ "設定解除という事でいいのかな？\n"
									+ "設定消すよ","更新確認", JOptionPane.YES_NO_OPTION,
									JOptionPane.WARNING_MESSAGE);
									KickFg = false;
									if (option == JOptionPane.YES_OPTION){
										KickFg = true;
									}else {
										
									}
						}else {
							KickFg = true;
						}
					}
					
					if(KickFg) {
						String GetMsCourseGlpCd		= SelectCoueseGlp[1][TB_UseCoueseGlp.getSelectedIndex()];
						String GetMsCourseGlpName	= SelectCoueseGlp[2][TB_UseCoueseGlp.getSelectedIndex()];
						String GetMsCourseName		= GetMsCourse;
						
						for(int i=0;i<SelectCourse_CourseGlpCd.size();i++) {
							if(SelectCourse_CourseGlpCd.get(i).equals(GetMsCourseGlpCd)
									&& SelectCourse_CourseCd.get(i).equals(GetMsCourse)
									) {
								GetMsCourseGlpName	= SelectCourse_CourseGlpName.get(i);
								GetMsCourseName		= SelectCourse_CourseName.get(i);
							}
						}
						if("".equals(GetMsCourse)) {
							GetMsCourseGlpCd	= "";
							GetMsCourseGlpName	= "";
							GetMsCourse			= "";
							GetMsCourseName		= "";
							GetMsEda			= 0;
						}
						
						int StatusErrCount	= 0;
						for(int i=0;i<RowCount;i++) {
							if((boolean)TgtDataMsFmTableModel.getValueAt(i, ColTgtMsFg)) {
								if("0".equals(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMstStatus))) {
									TgtDataMsFmTableModel.setValueAt(GetMsCourseGlpCd	, i, ColTgtMsCourseGpCd);
									TgtDataMsFmTableModel.setValueAt(GetMsCourseGlpName	, i, ColTgtMsCourseGpName);
									TgtDataMsFmTableModel.setValueAt(GetMsCourse		, i, ColTgtMsCourseCD);
									TgtDataMsFmTableModel.setValueAt(GetMsCourseName	, i, ColTgtMsCourseName);
									TgtDataMsFmTableModel.setValueAt(""+GetMsEda		, i, ColTgtMsCourseCDEda);
								}else {
									StatusErrCount	= StatusErrCount+1;
								}
								KickFg = true;
							}
						}
						
						if(0<StatusErrCount) {
							JOptionPane.showMessageDialog(null, "既に配車済みで更新できない情報"+StatusErrCount+"件はスキップしたからね");
						}
					}
					RenewFg = true;
				}
			}
		});
		
		AllSelect.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = TgtDataMsFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.removeRow(0);
					}
					TB_MsControlWeight.setText("0");
					
					boolean setBl	= AllSelect.isSelected();
					if(AllSelect.isSelected()) {
						AnySelectMode.setSelected(true);
					}else {
						
					}
					RowCount	= MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.setValueAt(setBl, i, ColTgtFg);
					}
					
					TgtDataMsFmTableModelRefresh(SetData
							,MainFmTableModel,TgtDataMsFmTableModel
							,tbTgtDataMs
							,TB_MsControlWeight,MsAnySelectMode,MsAllSelect);
					
					RenewFg = true;
				}
			}
		});
		
		MsAnySelectMode.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount	= TgtDataMsFmTableModel.getRowCount();
					
					boolean SetFg = MsAnySelectMode.isSelected();
					
					((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.setValueAt(false, i, ColTgtMsFg);
					}
					
					MsAllSelect.setSelected(false);
					
					RenewFg = true;
				}
			}
		});
		
		MsAllSelect.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount	= TgtDataMsFmTableModel.getRowCount();
					
					boolean SetFg = MsAllSelect.isSelected();
					
					((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.setValueAt(SetFg, i, ColTgtMsFg);
					}
					if(SetFg) {
						MsAnySelectMode.setSelected(true);
					}
					
					float TotalWeight	= (float)0;
					for(int i=0;i<RowCount;i++){
						if((boolean)TgtDataMsFmTableModel.getValueAt(i, ColTgtMsFg)) {
							TotalWeight	= TotalWeight+B100_TextControl.TextToFloat(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsTotalWeight));
						}
					};
					TB_MsControlWeight.setText(String.format("%.2f", TotalWeight));
					
					RenewFg = true;
				}
			}
		});
		
		//JISCD仕訳ボタン押下時の挙動
		JISDispatchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					boolean DispatchAll	= AutomaticDispatchAll.isSelected();
					
					int RowCount	= TgtDataMsFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.removeRow(0);
					}
					TB_MsControlWeight.setText("0");
					MsAnySelectMode.setSelected(false);
					MsAllSelect.setSelected(false);
					
					RowCount	= MainFmTableModel.getRowCount();
					
					ArrayList<String> SearchName = new ArrayList<String>();
					ArrayList<String> SearchMunicipalityCd = new ArrayList<String>();
					boolean AllSearch = false;
					for(int i=0;i<RowCount;i++) {
						String TgtDeliJIS		=  ""+MainFmTableModel.getValueAt(i,ColTgtDeliJIS);
						SearchMunicipalityCd.add(TgtDeliJIS);
					}
					
					Object[][] MunicipalityRt = M100_PostMstRt.MunicipalityRt(
																			SearchName,
																			SearchMunicipalityCd,
																			AllSearch);
					boolean KickFg	= false;
					for(int i=0;i<RowCount;i++) {
						boolean RenewCheck	= false;
						MainFmTableModel.setValueAt(false,i,ColTgtFg);
						
						String TgtDeliCd		= ""+MainFmTableModel.getValueAt(i,ColTgtDeliCd);
						String TgtSetCourseCd	= ""+MainFmTableModel.getValueAt(i,ColTgtSetCourseCd);
						String TgtStatus		= ""+MainFmTableModel.getValueAt(i,ColTgtStatus);
						String TgtDeliJIS		=  ""+MainFmTableModel.getValueAt(i,ColTgtDeliJIS);
						String TgtSeq			=  ""+MainFmTableModel.getValueAt(i,ColTgtSeq);
						String SetName			= "";
						
						if("0".equals(TgtStatus)&&(DispatchAll||"".equals(TgtSetCourseCd))) {
							RenewCheck	= true;
							KickFg	= true;
							MainFmTableModel.setValueAt(TgtDeliJIS,i,ColTgtSetCourseCd);
							MainFmTableModel.setValueAt(TgtDeliJIS,i,ColTgtSetCourseName);
							MainFmTableModel.setValueAt("0",i,ColTgtSetCourseEda);
							MainFmTableModel.setValueAt("JIS",i,ColTgtSetCourseGpCd);
							MainFmTableModel.setValueAt("JIS",i,ColTgtSetCourseGpName);
							
							for(int i01=0;i01<MunicipalityRt.length;i01++) {
								String GetPREFECTURES		= (String)MunicipalityRt[i01][M100_PostMstRt.ColMunicipalityRtPREFECTURES];				//県
								String GetMUNICI01			= (String)MunicipalityRt[i01][M100_PostMstRt.ColMunicipalityRtMUNICI01];				//市区町村
								String GetMUNICIPALITY_CD	= (String)MunicipalityRt[i01][M100_PostMstRt.ColMunicipalityRtMUNICIPALITY_CD];		//市区町村CD
								if(GetMUNICIPALITY_CD.equals(TgtDeliJIS)) {
									SetName	= GetPREFECTURES+GetMUNICI01;
									MainFmTableModel.setValueAt(SetName,i,ColTgtSetCourseName);
									i01=MunicipalityRt.length+1;
								}
							}
							
							for(int i01=0;i01<SetData.length;i01++) {
								if(TgtSeq.equals(""+SetData[i01][ColSourceSetKey])) {
									SetData[i01][ColSourceSetCourseGpCd]		= "JIS";
									SetData[i01][ColSourceSetCourseCD]		= TgtDeliJIS;
									SetData[i01][ColSourceSetCourseCDEda]	= 0;
									SetData[i01][ColSourceSetCourseGpName]	= "JIS";
									SetData[i01][ColSourceSetCourseName]		= SetName;
								}
							}
						}
					}
					
					if(KickFg) {
						String TgtClGpCD	= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
						String TgtPrefecuturesSelect01	= PrefecuturesSelectList[1][TB_PrefecuturesSelect01.getSelectedIndex()];
						String TgtPrefecuturesSelect02	= PrefecuturesSelectList[1][TB_PrefecuturesSelect02.getSelectedIndex()];
						String TgtPrefecuturesSelect03	= PrefecuturesSelectList[1][TB_PrefecuturesSelect03.getSelectedIndex()];
						String TgtPrefecuturesSelect04	= PrefecuturesSelectList[1][TB_PrefecuturesSelect04.getSelectedIndex()];
						String TgtPrefecuturesSelect05	= PrefecuturesSelectList[1][TB_PrefecuturesSelect05.getSelectedIndex()];
						//表示リフレッシュ
						ViewRefresh(SetData
								,MainFmTableModel
								,CourseListFmTableModel
								,TgtDataMsFmTableModel
								,tb01
								,tbCourseList
								,tbTgtDataMs
								,AllSelect,MsAllSelect,TB_MsCourse,TB_MsEa
								,((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame])
								,TgtClGpCD
								,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05
								);
					}
					RenewFg = true;
				}
			}
		});
		
		//自動配車ボタン押下時の挙動
		AutomaticDispatchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					boolean DispatchAll	= AutomaticDispatchAll.isSelected();
					
					int RowCount	= TgtDataMsFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.removeRow(0);
					}
					TB_MsControlWeight.setText("0");
					MsAnySelectMode.setSelected(false);
					MsAllSelect.setSelected(false);
					
					RowCount	= MainFmTableModel.getRowCount();
					boolean KickFg	= false;
					
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.setValueAt(false,i,ColTgtFg);
						
						String TgtDeliCd		= ""+MainFmTableModel.getValueAt(i,ColTgtDeliCd);
						String TgtSetCourseCd	= ""+MainFmTableModel.getValueAt(i,ColTgtSetCourseCd);
						String TgtStatus= ""+MainFmTableModel.getValueAt(i,ColTgtStatus);
						String TgtSeq			=  ""+MainFmTableModel.getValueAt(i,ColTgtSeq);
						
						if("0".equals(TgtStatus)&&(DispatchAll||"".equals(TgtSetCourseCd))) {
							for(int i01=0;i01<SelectCourseDelivery_DeliCd.size();i01++) {
								if(SelectCourseDelivery_DeliCd.get(i01).equals(TgtDeliCd)) {
									KickFg	= true;
									
									MainFmTableModel.setValueAt(SelectCourseDelivery_CourseCd.get(i01),i,ColTgtSetCourseCd);
									MainFmTableModel.setValueAt(SelectCourseDelivery_CourseName.get(i01),i,ColTgtSetCourseName);
									MainFmTableModel.setValueAt("0",i,ColTgtSetCourseEda);
									MainFmTableModel.setValueAt(SelectCourseDelivery_CourseGlpCd.get(i01),i,ColTgtSetCourseGpCd);
									MainFmTableModel.setValueAt(SelectCourseDelivery_CourseGlpName.get(i01),i,ColTgtSetCourseGpName);
									
									for(int i02=0;i02<SetData.length;i02++) {
										if(TgtSeq.equals(""+SetData[i02][ColSourceSetKey])) {
											SetData[i02][ColSourceSetCourseGpCd]		= SelectCourseDelivery_CourseGlpCd.get(i01);
											SetData[i02][ColSourceSetCourseCD]		= SelectCourseDelivery_CourseCd.get(i01);
											SetData[i02][ColSourceSetCourseCDEda]	= 0;
											SetData[i02][ColSourceSetCourseGpName]	= SelectCourseDelivery_CourseGlpName.get(i01);
											SetData[i02][ColSourceSetCourseName]		= SelectCourseDelivery_CourseName.get(i01);
										}
									}
									
									i01=SelectCourseDelivery_DeliCd.size()+1;
								}
							}
						}
					}
					
					if(KickFg) {
						String TgtClGpCD	= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
						String TgtPrefecuturesSelect01	= PrefecuturesSelectList[1][TB_PrefecuturesSelect01.getSelectedIndex()];
						String TgtPrefecuturesSelect02	= PrefecuturesSelectList[1][TB_PrefecuturesSelect02.getSelectedIndex()];
						String TgtPrefecuturesSelect03	= PrefecuturesSelectList[1][TB_PrefecuturesSelect03.getSelectedIndex()];
						String TgtPrefecuturesSelect04	= PrefecuturesSelectList[1][TB_PrefecuturesSelect04.getSelectedIndex()];
						String TgtPrefecuturesSelect05	= PrefecuturesSelectList[1][TB_PrefecuturesSelect05.getSelectedIndex()];
						//表示リフレッシュ
						ViewRefresh(SetData
								,MainFmTableModel
								,CourseListFmTableModel
								,TgtDataMsFmTableModel
								,tb01
								,tbCourseList
								,tbTgtDataMs
								,AllSelect,MsAllSelect,TB_MsCourse,TB_MsEa
								,((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame])
								,TgtClGpCD
								,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05
								);
					}
					RenewFg = true;
				}
			}
		});
		
		
		//利用コースコード選択時の挙動
		TB_UseCoueseGlp.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount	= SelectCourse_CourseGlpCd.size();
					for(int i=0;i<RowCount;i++) {
						SelectCourse_CourseGlpCd.remove(0);
						SelectCourse_CourseGlpName.remove(0);
						SelectCourse_CourseCd.remove(0);
						SelectCourse_CourseName.remove(0);
					}
					
					RowCount	= SelectCourseDelivery_CourseGlpCd.size();
					for(int i=0;i<RowCount;i++) {
						SelectCourseDelivery_CourseGlpCd.remove(0);
						SelectCourseDelivery_CourseGlpName.remove(0);
						SelectCourseDelivery_CourseCd.remove(0);
						SelectCourseDelivery_CourseName.remove(0);
						SelectCourseDelivery_DeliCd.remove(0);
					}
					String TgtWhCd	= B100_DefaultVariable.WhList[1][TB_SearchWhCd.getSelectedIndex()];
					String CourseGpCd	= SelectCoueseGlp[1][TB_UseCoueseGlp.getSelectedIndex()];
					
					if(!"".equals(CourseGpCd)) {
						Object[][] CourseMSTRt			= CourseMSTRt(TgtWhCd,CourseGpCd);
						Object[][] CourseDeliveryMSTRt	= CourseDeliveryMSTRt(TgtWhCd,CourseGpCd);
						
						for(int i=0;i<CourseMSTRt.length;i++) {
							String GetCourseGpCd			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseGpCd];
							String GetCourseGpName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseGpName];
							String GetCourseCd				= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseCd];
							String GetCourseName			= (String)CourseMSTRt[i][M100_CourseMSTRt.ColCourseName];
							
							SelectCourse_CourseGlpCd.add(GetCourseGpCd);
							SelectCourse_CourseGlpName.add(GetCourseGpName);
							SelectCourse_CourseCd.add(GetCourseCd);
							SelectCourse_CourseName.add(GetCourseName);
						}
						
						for(int i=0;i<CourseDeliveryMSTRt.length;i++) {
							String GetCourseGpCd			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseGpCd];
							String GetCourseGpName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseGpName];
							String GetCourseCd				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseCd];
							String GetCourseName			= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColCourseName];
							String GetDeliCd				= (String)CourseDeliveryMSTRt[i][M100_CourseDeliveryMSTRt.ColDeliCd];
							
							SelectCourseDelivery_CourseGlpCd.add(GetCourseGpCd);
							SelectCourseDelivery_CourseGlpName.add(GetCourseGpName);
							SelectCourseDelivery_CourseCd.add(GetCourseCd);
							SelectCourseDelivery_CourseName.add(GetCourseName);
							SelectCourseDelivery_DeliCd.add(GetDeliCd);
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//コース設定メインテーブル操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					int row_count = MainFmTableModel.getRowCount();
					Boolean blShift = false;
					int TgtRow = -1;
					if(AnySelectMode.isSelected()) {
						for(int i=0;i<row_count;i++){
							if(i!=e.getFirstRow()){
							}else {
								TgtRow	= i;
							}
						}
					}else {
						Boolean setBL=Boolean.valueOf(false);
						for(int i=0;i<row_count;i++){
							if(i!=e.getFirstRow()){
								if((boolean)MainFmTableModel.getValueAt(i, 0)) {
									blShift = true;
								}
								MainFmTableModel.setValueAt(setBL, i, 0);
							}else {
								TgtRow	= i;
							}
						}
					}	
					
					for(int i=0;i<row_count;i++){
						if(TgtRow	!= i){
						}else {
							if(blShift) {
								MainFmTableModel.setValueAt(true, i, 0);
							}
							String CheckCourseGpCd		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseGpCd));
							String CheckCourseCd		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseCd));
							int CheckCourseEda			= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseEda));
							String CheckStatus			= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtStatus));
							int CheckTgtSeq				= B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i, ColTgtSeq));
							String CheckCourseName		= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseName));
							String CheckCourseGpName	= B100_TextControl.Trim(""+MainFmTableModel.getValueAt(i, ColTgtSetCourseGpName));
							
							String SetCourseCd		= CheckCourseCd;
							String SetCourseGpCd	= CheckCourseGpCd;
							String SettCourseGpName	= CheckCourseGpName;
							String SetCourseName	= CheckCourseName;
							int SetCourseEda		= CheckCourseEda;
							
							if("0".equals(CheckStatus)) {
								for(int i01=0;i01<SetData.length;i01++) {
									String GetCourseGpCd			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseGpCd]);	
									String GetCourseGpName			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseGpName]);
									String GetCourseCD				= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseCD]);
									String GetCourseName			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseName]);
									int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetCourseCDEda]);
									int GetTgtSeq					= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetKey]);
									
									if(CheckTgtSeq==GetTgtSeq) {
										if(SetCourseCd.equals(GetCourseCD)) {
											
										}else {
											SetCourseName		= SetCourseCd;
											SetCourseGpCd		= SelectCoueseGlp[1][TB_UseCoueseGlp.getSelectedIndex()];
											SettCourseGpName	= SelectCoueseGlp[2][TB_UseCoueseGlp.getSelectedIndex()];
										}
									}
								}
								
								for(int i01=0;i01<SelectCourse_CourseCd.size();i01++) {
									if(SelectCourse_CourseCd.get(i01).equals(CheckCourseCd)) {
										SetCourseGpCd		= SelectCourse_CourseGlpCd.get(i01);
										SettCourseGpName	= SelectCourse_CourseGlpName.get(i01);
										SetCourseName		= SelectCourse_CourseName.get(i01);
										SetCourseGpCd		= SelectCoueseGlp[1][TB_UseCoueseGlp.getSelectedIndex()];
										SettCourseGpName	= SelectCoueseGlp[2][TB_UseCoueseGlp.getSelectedIndex()];
										
										i01=SelectCourse_CourseCd.size()+1;
									}
								}
								
							}else {
								for(int i01=0;i01<SetData.length;i01++) {
									String GetCourseGpCd			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseGpCd]);	
									String GetCourseGpName			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseGpName]);
									String GetCourseCD				= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseCD]);
									String GetCourseName			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseName]);
									int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i01][T100_OkuriHdRt.ColCourseCDEda]);
									int GetTgtSeq					= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetKey]);
									if(CheckTgtSeq==GetTgtSeq) {
										if(CheckCourseGpCd.equals(GetCourseGpCd)&&CheckCourseCd.equals(GetCourseCD)&&CheckCourseEda==GetCourseCDEda) {
											
										}else {
											JOptionPane.showMessageDialog(null, "配車済みなのでコース変更は無理やから元戻すで");
											SetCourseCd			= GetCourseCD;
											SetCourseGpCd		= GetCourseGpCd;
											SettCourseGpName	= GetCourseGpName;
											SetCourseName		= GetCourseName;
											SetCourseEda		= GetCourseCDEda;
										}
									}
									
								}
							}
							
							if("".equals(SetCourseCd)) {
								SetCourseGpCd		= "";
								SettCourseGpName	= "";
								SetCourseName		= "";
								SetCourseEda		= 0;
							}
							MainFmTableModel.setValueAt(SetCourseGpCd		, i, ColTgtSetCourseGpCd);
							MainFmTableModel.setValueAt(SettCourseGpName	, i, ColTgtSetCourseGpName);
							MainFmTableModel.setValueAt(SetCourseCd			, i, ColTgtSetCourseCd);
							MainFmTableModel.setValueAt(SetCourseName		, i, ColTgtSetCourseName);
							MainFmTableModel.setValueAt(SetCourseEda		, i, ColTgtSetCourseEda);
							
							boolean RenewCheck = false;
							for(int i01=0;i01<SetData.length;i01++) {
								if(CheckTgtSeq==B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetKey])) {
									if(SetCourseGpCd.equals((String)SetData[i01][ColSourceSetCourseGpCd])
											&& SetCourseCd.equals((String)SetData[i01][ColSourceSetCourseCD])
											&& SetCourseEda==B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetCourseCDEda])
											) {
									}else {
										SetData[i01][ColSourceSetCourseGpCd]		= SetCourseGpCd;
										SetData[i01][ColSourceSetCourseCD]		= SetCourseCd;
										SetData[i01][ColSourceSetCourseCDEda]	= SetCourseEda;
										SetData[i01][ColSourceSetCourseGpName]	= SettCourseGpName;
										SetData[i01][ColSourceSetCourseName]		= SetCourseName;
										RenewCheck = true;
									}
								}
							}
							if(RenewCheck) {
								int RowCount = CourseListFmTableModel.getRowCount();
								for(int i01=0;i01<RowCount;i01++) {
									CourseListFmTableModel.removeRow(0);
								}
								Object[][] CourseData	= CourseDataCreate(SetData);
								for(int i01=0;i01<CourseData.length;i01++) {
									CourseListFmTableModel.addRow(CourseData[i01]);
								}
								if(0<CourseData.length) {
									B100_TableControl.AddSortON(tbCourseList,CourseListFmTableModel);
								}else {
									B100_TableControl.AddSortOFF(tbCourseList,CourseListFmTableModel);
								}
							}
						}
					}
					
					TgtDataMsFmTableModelRefresh(SetData
							,MainFmTableModel,TgtDataMsFmTableModel
							,tbTgtDataMs
							,TB_MsControlWeight,MsAnySelectMode,MsAllSelect);
					
					RenewFg = true;
				}
			}
		});
		
		//伝票毎コース設定操作時の挙動
		TgtDataMsFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					TB_MsControlWeight.setText("0");
					WT200_OkuriMsSearchSubFm.RenewFg = false;
					boolean OnFg = false;
					int row_count = tbTgtDataMs.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							if(MsAnySelectMode.isSelected()) {
								
							}else{
								TgtDataMsFmTableModel.setValueAt(setBL, i, 0);
							}
						}else {
							String TgtClCd = A00000_Main.ClCd;
							ArrayList<String> TgtOkuriNo = new ArrayList<String>();
							
							if((boolean)TgtDataMsFmTableModel.getValueAt(i, 0)) {
								TgtClCd = ""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsClCd);
								TgtOkuriNo.add(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsOkuriNo));
								OnFg = true;
							}
							
							//サブ画面表示内容更新
							String CheckOkuriNo = "";
							if(0<TgtOkuriNo.size()) {CheckOkuriNo=TgtOkuriNo.get(0);}
							WT200_OkuriMsSearchSubFm.RenewFg = false;
							WT200_OkuriMsSearchSubFm.OkuriMsSearchSubFmControl(TgtClCd,CheckOkuriNo,OkuriMsSearchSubFm);
							
							if(OnFg) {
								if(MsViewMode) {
									((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
									((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(true);
								}else {
									((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
								}
							}else {
								((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
							}
							WT200_OkuriMsSearchSubFm.RenewFg = true;
							
							String CheckOkurino			= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsOkuriNo));	
							String CheckInvoiceWhCd		= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsInvoiceWhCd));	
							String CheckClCd			= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsClCd));	
							String CheckCourseGpCd		= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseGpCd));	
							String CheckCourseCd		= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseCD));	
							int CheckCourseEda			= B100_TextControl.TextToInt(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseCDEda));	
							int CheckStatus				= B100_TextControl.TextToInt(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMstStatus));	
							int CheckTgtSeq				= B100_TextControl.TextToInt(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsSeq));	
							String CheckCourseName		= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseName));	
							String CheckCourseGpName	= B100_TextControl.Trim(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsCourseGpName));	
							
							String SetCourseCd			= CheckCourseCd;
							String SetCourseGpCd		= CheckCourseGpCd;
							String SettCourseGpName		= CheckCourseGpName;
							String SetCourseName		= CheckCourseName;
							int SetCourseEda			= CheckCourseEda;
							
							if(0==CheckStatus) {
								for(int i01=0;i01<SetData.length;i01++) {
									String GetClCd					= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColClCd]);	
									String GetInvoiceWhCd			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColInvoiceWhCd]);	
									String GetOkuriNo				= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColOkuriNo]);	
									String GetCourseGpCd			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseGpCd]);	
									String GetCourseGpName			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseGpName]);
									String GetCourseCD				= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseCD]);
									String GetCourseName			= B100_TextControl.Trim((String)SetData[i01][ColSourceSetCourseName]);
									int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetCourseCDEda]);
									int GetTgtSeq					= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetKey]);
									
									if(CheckOkurino.equals(GetOkuriNo) && CheckInvoiceWhCd.equals(GetInvoiceWhCd) && CheckClCd.equals(GetClCd)) {
										if(SetCourseCd.equals(GetCourseCD)) {
											
										}else {
											SetCourseCd			= CheckCourseCd;
											SetCourseGpCd		= SelectCoueseGlp[1][TB_UseCoueseGlp.getSelectedIndex()];
											SettCourseGpName	= SelectCoueseGlp[2][TB_UseCoueseGlp.getSelectedIndex()];
											SetCourseName		= CheckCourseCd;
											SetCourseEda		= CheckCourseEda;
										}
									}
								}
								
								for(int i01=0;i01<SelectCourse_CourseCd.size();i01++) {
									if(SelectCourse_CourseCd.get(i01).equals(CheckCourseCd)) {
										SetCourseGpCd		= SelectCourse_CourseGlpCd.get(i01);
										SettCourseGpName	= SelectCourse_CourseGlpName.get(i01);
										SetCourseName		= SelectCourse_CourseName.get(i01);
										
										i01=SelectCourse_CourseCd.size()+1;
									}
								}
							}else {
								for(int i01=0;i01<SetData.length;i01++) {
									String GetClCd					= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColClCd]);	
									String GetInvoiceWhCd			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColInvoiceWhCd]);	
									String GetOkuriNo				= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColOkuriNo]);	
									String GetCourseGpCd			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseGpCd]);		
									String GetCourseGpName			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseGpName]);	
									String GetCourseCD				= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseCD]);	
									String GetCourseName			= B100_TextControl.Trim((String)SetData[i01][T100_OkuriHdRt.ColCourseName]);	
									int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i01][T100_OkuriHdRt.ColCourseCDEda]);	
									int GetTgtSeq					= B100_TextControl.TextToInt(""+SetData[i01][ColSourceSetKey]);	
									if(CheckOkurino.equals(GetOkuriNo) && CheckInvoiceWhCd.equals(GetInvoiceWhCd) && CheckClCd.equals(GetClCd)) {
										if(CheckCourseGpCd.equals(GetCourseGpCd)&&CheckCourseCd.equals(GetCourseCD)&&CheckCourseEda==GetCourseCDEda) {
											
										}else {
											JOptionPane.showMessageDialog(null, "配車済みなのでコース変更は無理やから元戻すで");
											SetCourseCd			= GetCourseCD;
											SetCourseGpCd		= GetCourseGpCd;
											SettCourseGpName	= GetCourseGpName;
											SetCourseName		= GetCourseName;
											SetCourseEda		= GetCourseCDEda;
										}
									}
								}
							}
							if("".equals(SetCourseCd)) {
								SetCourseCd			= "";
								SetCourseGpCd		= "";
								SettCourseGpName	= "";
								SetCourseName		= "";
								SetCourseEda		= 0;
							}
							
							TgtDataMsFmTableModel.setValueAt(SetCourseGpCd		, i, ColTgtMsCourseGpCd);
							TgtDataMsFmTableModel.setValueAt(SetCourseCd		, i, ColTgtMsCourseCD);
							TgtDataMsFmTableModel.setValueAt(SetCourseEda		, i, ColTgtMsCourseCDEda);
							TgtDataMsFmTableModel.setValueAt(SetCourseName		, i, ColTgtMsCourseName);
							TgtDataMsFmTableModel.setValueAt(SettCourseGpName	, i, ColTgtMsCourseGpName);
						}
					}
					float TotalWeight	= (float)0;
					for(int i=0;i<row_count;i++){
						if((boolean)TgtDataMsFmTableModel.getValueAt(i, ColTgtMsFg)) {
							TotalWeight	= TotalWeight+B100_TextControl.TextToFloat(""+TgtDataMsFmTableModel.getValueAt(i, ColTgtMsTotalWeight));
						}
					};
					TB_MsControlWeight.setText(String.format("%.2f", TotalWeight));
					RenewFg = true;
				}
			}
		});
		
		//コース一覧操作時の挙動
		CourseListFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					boolean ViewCheck =false;
					CourseMsView_fm.setVisible(false);
					String TgtCourseMsCourseCd		= "";
					String TgtCourseMsCourseName	= "";
					String TgtCourseMsCourseGpCd	= "";
					String TgtCourseMsCourseGpName	= "";
					int TgtCourseMsCourseCDEda	= 0;
					
					int RowCount = CourseListFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++){
						if(i!=e.getFirstRow()){
							CourseListFmTableModel.setValueAt(false, i, 0);
						}else {
							if((boolean)CourseListFmTableModel.getValueAt(i, ColCourseListFg)) {
								TgtCourseMsCourseCd		= B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseCd));
								TgtCourseMsCourseName	= B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseName));
								TgtCourseMsCourseGpCd	= B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseGpCd));
								TgtCourseMsCourseGpName	= B100_TextControl.Trim(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseGpName));
								TgtCourseMsCourseCDEda	= B100_TextControl.TextToInt(""+CourseListFmTableModel.getValueAt(i, ColCourseListCourseCDEda));
								ViewCheck = true;
							}
						}
					}
					TB_SelectCourseGlpCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(SelectCoueseGlp[1]	,TgtCourseMsCourseGpCd,true));
					TB_SelectCourseCd.setText(TgtCourseMsCourseCd);
					TB_SelectCourseEda.setText(""+TgtCourseMsCourseCDEda);
					
					CourseMsViewSet(
							 TgtCourseMsCourseCd
							,TgtCourseMsCourseName
							,TgtCourseMsCourseGpCd
							,TgtCourseMsCourseGpName
							,TgtCourseMsCourseCDEda
							,SetData
							,TB_CourseMsCourseCd
							,TB_CourseMsCourseName
							,TB_CourseMsCourseGpCd
							,TB_CourseMsCourseGpName
							,TB_CourseMsCourseCDEda
							,CourseMsFmTableModel
							,tbCourseMs
							);
					
					if(CourseMsViewMode) {
						if(ViewCheck) {
							CourseMsView_fm.setVisible(true);
						}
					}else {
						CourseMsView_fm.setVisible(false);
					}
					
					RenewFg = true;
				}
			}
		});
		
		
		//送り状情報参照ボタン押下時の挙動
		OkuriViewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					if(MsViewMode) {
						MsViewMode		= false;
					}else {
						MsViewMode		= true;
						((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(true);
					}
					
					RenewFg = true;
				}
			}
		});
		
		
		AnySelectMode.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					int row_count = MainFmTableModel.getRowCount();
					for(int i=0;i<row_count;i++) {
						MainFmTableModel.setValueAt(false, i, 0);
					}
					
					int RowCount	= TgtDataMsFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						TgtDataMsFmTableModel.removeRow(0);
					}
					TB_MsControlWeight.setText("0");
					
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
            	((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).dispose();
            	
            	CourseMsView_fm.setVisible(false);
            	CourseMsView_fm.dispose();
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				AssortSet(0,0);
			}
		});
	}
	
	private static void TgtDataMsFmTableModelRefresh(Object[][] SetData
			,DefaultTableModel MainFmTableModel,DefaultTableModel TgtDataMsFmTableModel
			,JTable tbTgtDataMs
			,JLabel TB_MsControlWeight,JCheckBox MsAnySelectMode,JCheckBox MsAllSelect) {
		
		int RowCount	= TgtDataMsFmTableModel.getRowCount();
		for(int i=0;i<RowCount;i++) {
			TgtDataMsFmTableModel.removeRow(0);
		}
		TB_MsControlWeight.setText("0");
		MsAnySelectMode.setSelected(false);
		MsAllSelect.setSelected(false);
		ArrayList<Integer>	TgtSeq = new ArrayList<Integer>();
		ArrayList<String>	TgtSetCourseGp 		= new ArrayList<String>();
		ArrayList<String>	TgtSetCourse 		= new ArrayList<String>();
		ArrayList<Integer>	TgtSetCourseEda 	= new ArrayList<Integer>();
		
		ArrayList<String>	TgtSetCourseGpName 		= new ArrayList<String>();
		ArrayList<String>	TgtSetCourseName 		= new ArrayList<String>();
		
		int row_count = MainFmTableModel.getRowCount();
		for(int i=0;i<row_count;i++){
			if((boolean)MainFmTableModel.getValueAt(i, 0)) {
				TgtSeq.add(B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i, ColTgtSeq)));
				TgtSetCourseEda.add(B100_TextControl.TextToInt(""+MainFmTableModel.getValueAt(i,ColTgtSetCourseEda)));
				TgtSetCourse.add(""+MainFmTableModel.getValueAt(i,ColTgtSetCourseCd));
				TgtSetCourseGp.add(""+MainFmTableModel.getValueAt(i,ColTgtSetCourseGpCd));
				TgtSetCourseGpName.add(""+MainFmTableModel.getValueAt(i,ColTgtSetCourseGpName));
				TgtSetCourseName.add(""+MainFmTableModel.getValueAt(i,ColTgtSetCourseName));
			}
		}
		boolean HitFg = false;
		for(int i=0;i<TgtSeq.size();i++) {
			for(int i01=0;i01<SetData.length;i01++) {
				if(TgtSeq.get(i)==(int)SetData[i01][ColSourceSetKey]) {
					Object[] SetOb = new Object[RtAssortSetTgtDataMs().length];
					
					
					String GetClCd					= (String)SetData[i01][T100_OkuriHdRt.ColClCd];					//荷主コード
					String GetCLName01				= (String)SetData[i01][T100_OkuriHdRt.ColCLName01];				//荷主名
					int GetStatus					= (int)SetData[i01][T100_OkuriHdRt.ColStatus];						//状況
					String GetInvoiceWhCd			= (String)SetData[i01][T100_OkuriHdRt.ColInvoiceWhCd];			//倉庫コード
					String GetOkuriNo				= (String)SetData[i01][T100_OkuriHdRt.ColOkuriNo];					//送り状番号
					String GetDeliName01			= (String)SetData[i01][T100_OkuriHdRt.ColDeliName01];				//荷届先名01
					String GetClDeliNo				= (String)SetData[i01][T100_OkuriHdRt.ColClDeliNo];				//荷主管理番号
					float GetTotalWeight			= (float)SetData[i01][T100_OkuriHdRt.ColTotalWeight];				//荷物重量(kg)
					float GetTotalSize				= (float)SetData[i01][T100_OkuriHdRt.ColTotalSize];				//荷物サイズ
					int GetTotalQty					= (int)SetData[i01][T100_OkuriHdRt.ColTotalQty];					//個口数
					
					SetOb[ColTgtMsFg]				= false;
					SetOb[ColTgtMsCLName01]		= GetCLName01;
					SetOb[ColTgtMsClDeliNo]		= GetClDeliNo;
					SetOb[ColTgtMstStatus]		= GetStatus;
					SetOb[ColTgtMsTotalWeight]	= String.format("%.2f", GetTotalWeight);
					SetOb[ColTgtMsTotalSize]		= String.format("%.2f", GetTotalSize);
					SetOb[ColTgtMsTotalQty]		= GetTotalQty;
					SetOb[ColTgtMsCourseCD]		= TgtSetCourse.get(i);
					SetOb[ColTgtMsCourseName]	= TgtSetCourseName.get(i);
					SetOb[ColTgtMsCourseCDEda]	= TgtSetCourseEda.get(i);
					SetOb[ColTgtMsDeliName]		= GetDeliName01;
					SetOb[ColTgtMsCourseGpCd]	= TgtSetCourseGp.get(i);
					SetOb[ColTgtMsCourseGpName]	= TgtSetCourseGpName.get(i);
					SetOb[ColTgtMsInvoiceWhCd]	= GetInvoiceWhCd;
					SetOb[ColTgtMsClCd]			= GetClCd;
					SetOb[ColTgtMsOkuriNo]		= GetOkuriNo;
					SetOb[ColTgtMsSeq]				= TgtSeq.get(i);
					
					TgtDataMsFmTableModel.addRow(SetOb);
					
					HitFg = true;
				}
			}
		}
		if(HitFg) {
			B100_TableControl.AddSortON(tbTgtDataMs,TgtDataMsFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tbTgtDataMs,TgtDataMsFmTableModel);
		}
		
	}
	
	//表示リフレッシュ
	private static void ViewRefresh(Object[][] SetData
			,DefaultTableModel MainFmTableModel
			,DefaultTableModel CourseListFmTableModel
			,DefaultTableModel TgtDataMsFmTableModel
			,JTable tb01
			,JTable tbCourseList
			,JTable tbTgtDataMs
			,JCheckBox AllSelect,JCheckBox MsAllSelect,JTextField TB_MsCourse,JTextField TB_MsEa
			,JFrame OkuriMsSearchSubFm
			,String TgtClGpCD
			,String TgtPrefecuturesSelect01,String TgtPrefecuturesSelect02,String TgtPrefecuturesSelect03,String TgtPrefecuturesSelect04,String TgtPrefecuturesSelect05
			) {
		Object[][] TgtData		= TgtDataCreate(SetData,TgtClGpCD
									,TgtPrefecuturesSelect01,TgtPrefecuturesSelect02,TgtPrefecuturesSelect03,TgtPrefecuturesSelect04,TgtPrefecuturesSelect05);
		Object[][] CourseData	= CourseDataCreate(SetData);
		
		int RowCount	= MainFmTableModel.getRowCount(); 
		for(int i=0;i<RowCount;i++) {
			MainFmTableModel.removeRow(0);
		}
				
		RowCount	= CourseListFmTableModel.getRowCount(); 
		for(int i=0;i<RowCount;i++) {
			CourseListFmTableModel.removeRow(0);
		}
		
		for(int i=0;i<TgtData.length;i++) {
			MainFmTableModel.addRow(TgtData[i]);
		}
		if(0<TgtData.length) {
			B100_TableControl.AddSortON(tb01,MainFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
		}
		
		for(int i=0;i<CourseData.length;i++) {
			CourseListFmTableModel.addRow(CourseData[i]);
		}
		if(0<CourseData.length) {
			B100_TableControl.AddSortON(tbCourseList,CourseListFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tbCourseList,CourseListFmTableModel);
		}
		RowCount	= TgtDataMsFmTableModel.getRowCount();
		for(int i=0;i<RowCount;i++) {
			TgtDataMsFmTableModel.removeRow(0);
		}
		B100_TableControl.AddSortOFF(tbTgtDataMs,TgtDataMsFmTableModel);
		
		AllSelect.setSelected(false);
		MsAllSelect.setSelected(false);
		TB_MsCourse.setText("");
		TB_MsEa.setText("0");
		
		OkuriMsSearchSubFm.setVisible(false);
		
	}
	
	private static void CourseMsViewSet(
			 String TgtCourseMsCourseCd
			,String TgtCourseMsCourseName
			,String TgtCourseMsCourseGpCd
			,String TgtCourseMsCourseGpName
			,int TgtCourseMsCourseCDEda
			,Object[][] SetData
			,JTextField  TB_CourseMsCourseCd
			,JTextField  TB_CourseMsCourseName
			,JTextField  TB_CourseMsCourseGpCd
			,JTextField  TB_CourseMsCourseGpName
			,JFormattedTextField TB_CourseMsCourseCDEda
			,DefaultTableModel CourseMsFmTableModel
			,JTable tbCourseMs
			){
		int RowCount = CourseMsFmTableModel.getRowCount();
		for(int i=0;i<RowCount;i++) {
			CourseMsFmTableModel.removeRow(0);
		}
		TB_CourseMsCourseCd.setText(TgtCourseMsCourseCd);
		TB_CourseMsCourseName.setText(TgtCourseMsCourseName);
		TB_CourseMsCourseGpCd.setText(TgtCourseMsCourseGpCd);
		TB_CourseMsCourseGpName.setText(TgtCourseMsCourseGpName);
		TB_CourseMsCourseCDEda.setText(""+TgtCourseMsCourseCDEda);
		
		Object[][] RtCourseMs	= RtCourseMs();
		boolean SortON = false;
		for(int i=0;i<SetData.length;i++) {
			String GetClCd					= (String)SetData[i][T100_OkuriHdRt.ColClCd];					//荷主コード
			String GetCLName01				= (String)SetData[i][T100_OkuriHdRt.ColCLName01];				//荷主名
			String GetInvoiceWhCd			= (String)SetData[i][T100_OkuriHdRt.ColInvoiceWhCd];			//倉庫コード
			String GetDeliName01			= (String)SetData[i][T100_OkuriHdRt.ColDeliName01];			//荷届先名01
			String GetOkuriNo				= (String)SetData[i][T100_OkuriHdRt.ColOkuriNo];				//送り状番号
			String GetPickupWhCd			= (String)SetData[i][T100_OkuriHdRt.ColPickupWhCd];			//集荷倉庫CD
			String GetPlanDate				= (String)SetData[i][T100_OkuriHdRt.ColPlanDate];				//出荷予定日
			String GetSPPlanDate			= (String)SetData[i][T100_OkuriHdRt.ColSPPlanDate];			//着日指定
			String GetSPTimeFG				= (String)SetData[i][T100_OkuriHdRt.ColSPTimeFG];				//時間指定区分
			String GetSPTimeStr				= (String)SetData[i][T100_OkuriHdRt.ColSPTimeStr];			//時間指定開始
			String GetSPTimeEnd				= (String)SetData[i][T100_OkuriHdRt.ColSPTimeEnd];			//時間指定終了
			float GetTotalWeight			= (float)SetData[i][T100_OkuriHdRt.ColTotalWeight];			//荷物重量(kg)
			float GetTotalSize				= (float)SetData[i][T100_OkuriHdRt.ColTotalSize];				//荷物サイズ
			int GetTotalQty					= (int)SetData[i][T100_OkuriHdRt.ColTotalQty];					//個口数
			String GetCom01					= (String)SetData[i][T100_OkuriHdRt.ColCom01];					//コメント01
			String GetCom02					= (String)SetData[i][T100_OkuriHdRt.ColCom02];					//コメント02
			String GetCom03					= (String)SetData[i][T100_OkuriHdRt.ColCom03];					//コメント03
			String GetCom04					= (String)SetData[i][T100_OkuriHdRt.ColCom04];					//コメント04
			String GetCom05					= (String)SetData[i][T100_OkuriHdRt.ColCom05];					//コメント05
			String GetDeliAdd01				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd01];			//荷届先住所01
			String GetDeliAdd02				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd02];			//荷届先住所02
			String GetDeliAdd03				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd03];			//荷届先住所03
			String GetDeliCd				= (String)SetData[i][T100_OkuriHdRt.ColDeliCd];				//荷届先コード
			int GetCourseMsSeq				= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetKey]);
			boolean GetCourseMsCourseTgt	= (boolean)SetData[i][ColSourceSetCourseTgt];
			int GetCourseMsStatus			= (int)SetData[i][T100_OkuriHdRt.ColStatus];
			String GetCourseGpCd			= (String)SetData[i][ColSourceSetCourseGpCd];			//コースグループコード
			String GetCourseCD				= (String)SetData[i][ColSourceSetCourseCD];				//一次配車コースコード
			int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);				//一次配車コースコード枝番
			String GetCourseGpName			= (String)SetData[i][ColSourceSetCourseGpName];			//コースグループ名
			String GetCourseName			= (String)SetData[i][ColSourceSetCourseName];			//一次配車コース名
			
			
			if(TgtCourseMsCourseCd.equals(GetCourseCD)
					&&TgtCourseMsCourseGpCd.equals(GetCourseGpCd)
					&&TgtCourseMsCourseCDEda==GetCourseCDEda
					) {
				Object[] SetOb = new Object[RtCourseMs.length];
				
				SetOb[ColCourseMsFg]				= false;
				SetOb[ColCourseMsCLName01]		= GetCLName01;
				SetOb[ColCourseMsDeliName]		= GetDeliName01;
				SetOb[ColCourseMsWeight]			= String.format("%.2f", GetTotalWeight);
				SetOb[ColCourseMsSize]			= String.format("%.2f", GetTotalSize);
				SetOb[ColCourseMsQty]				= GetTotalQty;
				SetOb[ColCourseMsSPPlanDate]		= GetSPPlanDate;
				SetOb[ColCourseMsSPTimeFG]		= GetSPTimeFG;
				SetOb[ColCourseMsTimeStr]		= GetSPTimeStr;
				SetOb[ColCourseMsTimeEnd]		= GetSPTimeEnd;
				SetOb[ColCourseMsCom01]			= GetCom01;
				SetOb[ColCourseMsCom02]			= GetCom02;
				SetOb[ColCourseMsCom03]			= GetCom03;
				SetOb[ColCourseMsCom04]			= GetCom04;
				SetOb[ColCourseMsCom05]			= GetCom05;
				SetOb[ColCourseMsDeliCd]			= GetDeliCd;
				SetOb[ColCourseMsDeliAdd]		= GetDeliAdd01+GetDeliAdd02+GetDeliAdd03;
				SetOb[ColCourseMsInvoiceWhCd]	= GetInvoiceWhCd;
				SetOb[ColCourseMsClCd]			= GetClCd;
				SetOb[ColCourseMsOkuriNo]		= GetOkuriNo;
				SetOb[ColCourseMsSeq]				= GetCourseMsSeq;
				if(GetCourseMsCourseTgt) {
					SetOb[ColCourseMsCourseTgt]		= 1;
				}else {
					SetOb[ColCourseMsCourseTgt]		= 0;
				}
				SetOb[ColCourseMsStatus]			= GetCourseMsStatus;
				
				CourseMsFmTableModel.addRow(SetOb);
				SortON = true;
			}
		}
		if(SortON) {
			B100_TableControl.AddSortON(tbCourseMs,CourseMsFmTableModel);
		}else {
			B100_TableControl.AddSortOFF(tbCourseMs,CourseMsFmTableModel);
		}
	}
	
	private static Object[][] CourseDataCreate(Object[][] SetData){	
		ArrayList<String> CourseListCourseGpCd		= new ArrayList<String>();
		ArrayList<String> CourseListCourseCd		= new ArrayList<String>();
		ArrayList<Integer> CourseListCourseCDEda	= new ArrayList<Integer>();
		
		ArrayList<String> CourseListCourseName		= new ArrayList<String>();
		ArrayList<Integer> CourseListDelicount		= new ArrayList<Integer>();
		ArrayList<Integer> CourseListOrdercount		= new ArrayList<Integer>();
		ArrayList<Float> CourseListlWeight			= new ArrayList<Float>();
		ArrayList<Float> CourseListlSize			= new ArrayList<Float>();
		ArrayList<Integer> CourseListQty			= new ArrayList<Integer>();
		ArrayList<String> CourseListCourseGpName	= new ArrayList<String>();
		
		for(int i=0;i<SetData.length;i++) {
			float GetTotalWeight			= (float)SetData[i][T100_OkuriHdRt.ColTotalWeight];		//荷物重量(kg)
			float GetTotalSize				= (float)SetData[i][T100_OkuriHdRt.ColTotalSize];			//荷物サイズ
			int GetTotalQty					= (int)SetData[i][T100_OkuriHdRt.ColTotalQty];				//個口数
			String GetCourseGpCd			= (String)SetData[i][ColSourceSetCourseGpCd];			//コースグループコード
			String GetCourseCD				= (String)SetData[i][ColSourceSetCourseCD];				//一次配車コースコード
			int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);				//一次配車コースコード枝番
			String GetCourseGpName			= (String)SetData[i][ColSourceSetCourseGpName];			//コースグループ名
			String GetCourseName			= (String)SetData[i][ColSourceSetCourseName];			//一次配車コース名
			
			boolean UnHitFg = true;
			for(int i01=0;i01<CourseListCourseGpCd.size();i01++) {
				if(CourseListCourseGpCd.get(i01).equals(GetCourseGpCd)
						&& CourseListCourseCd.get(i01).equals(GetCourseCD)
						&& CourseListCourseCDEda.get(i01)==GetCourseCDEda
						) {
					CourseListlWeight.set(i01,CourseListlWeight.get(i01)+GetTotalWeight);
					CourseListlSize.set(i01,CourseListlSize.get(i01)+GetTotalSize);
					CourseListQty.set(i01,CourseListQty.get(i01)+GetTotalQty);
					
					UnHitFg = false;
					i01=CourseListCourseGpCd.size()+1;
				}
			}
			
			if(UnHitFg) {
				CourseListCourseGpCd.add(GetCourseGpCd);
				CourseListCourseCd.add(GetCourseCD);
				CourseListCourseCDEda.add(GetCourseCDEda);
				
				CourseListCourseName.add(GetCourseName);
				CourseListDelicount.add(0);
				CourseListOrdercount.add(0);
				CourseListlWeight.add(GetTotalWeight);
				CourseListlSize.add(GetTotalSize);
				CourseListQty.add(GetTotalQty);
				CourseListCourseGpName.add(GetCourseGpName);
			}
		}
		for(int i01=0;i01<CourseListCourseGpCd.size();i01++) {
			int DeliCount = 0;
			int OrderCount = 0;
			ArrayList<String> DeliList	= new ArrayList<String>();
			
			for(int i=0;i<SetData.length;i++) {
				String GetCourseGpCd			= (String)SetData[i][ColSourceSetCourseGpCd];			//コースグループコード
				String GetCourseCD				= (String)SetData[i][ColSourceSetCourseCD];				//一次配車コースコード
				int GetCourseCDEda				= B100_TextControl.TextToInt(""+SetData[i][ColSourceSetCourseCDEda]);				//一次配車コースコード枝番
				String GetDeliCd				= (String)SetData[i][T100_OkuriHdRt.ColDeliCd];				//荷届先コード
				String GetDeliDepartmentCd		= (String)SetData[i][T100_OkuriHdRt.ColDeliDepartmentCd];	//部署CD
				
				if(CourseListCourseGpCd.get(i01).equals(GetCourseGpCd)
						&& CourseListCourseCd.get(i01).equals(GetCourseCD)
						&& CourseListCourseCDEda.get(i01)==GetCourseCDEda
						) {
					OrderCount	=	OrderCount+1;
					if("".equals(GetDeliCd)||"JIS".equals(GetDeliDepartmentCd)) {
						//届先が設定されていない又は市区町村コードで定義されている場合1伝票1届先扱いとする
						DeliCount	=	DeliCount+1;
					}else {
						DeliList.add(GetDeliCd);
					}
				}
			}
			
			DeliList	= B100_ArrayListControl.ArryListStringUniqueList(DeliList);
			DeliCount	= DeliCount+DeliList.size();
			
			CourseListDelicount.set(i01,DeliCount);
			CourseListOrdercount.set(i01,OrderCount);
		}
		Object[][] Rt	= new Object[CourseListCourseGpCd.size()][RtCourseList().length];
		for(int i01=0;i01<CourseListCourseGpCd.size();i01++) {
			Rt[i01][ColCourseListFg]				= false;
			Rt[i01][ColCourseListCourseName]		= CourseListCourseName.get(i01);
			Rt[i01][ColCourseListCourseCDEda]	= CourseListCourseCDEda.get(i01);
			Rt[i01][ColCourseListDelicount]		= CourseListDelicount.get(i01);
			Rt[i01][ColCourseListOrdercount]		= CourseListOrdercount.get(i01);
			Rt[i01][ColCourseListWeight]			= String.format("%.2f", CourseListlWeight.get(i01));
			Rt[i01][ColCourseListSize]			= String.format("%.2f", CourseListlSize.get(i01));
			
			Rt[i01][ColCourseListQty]				= CourseListQty.get(i01);
			Rt[i01][ColCourseListCourseGpCd]		= CourseListCourseGpCd.get(i01);
			Rt[i01][ColCourseListCourseGpName]	= CourseListCourseGpName.get(i01);
			Rt[i01][ColCourseListCourseCd]		= CourseListCourseCd.get(i01);
			
			if("".equals(CourseListCourseCd.get(i01))) {
				Rt[i01][ColCourseListCourseName]	= "コース未設定";
			}else {
				if("".equals(CourseListCourseName.get(i01))) {
					Rt[i01][ColCourseListCourseName]	= CourseListCourseCd.get(i01);
				}
			}
		}
		
		
		return Rt;
	}
	
	private static Object[][] TgtDataCreate(Object[][] SetData,String TgtClGpCD
			,String TgtPrefecuturesSelect01,String TgtPrefecuturesSelect02,String TgtPrefecuturesSelect03,String TgtPrefecuturesSelect04,String TgtPrefecuturesSelect05){
		ArrayList<String> TgtDeliCd				= new ArrayList<String>();
		ArrayList<String> TgtSetCourseGpCd		= new ArrayList<String>();
		ArrayList<String> TgtSetCourseCd		= new ArrayList<String>();
		ArrayList<Integer> TgtSetCourseEda		= new ArrayList<Integer>();
		
		ArrayList<String> TgtDeliveryTypeCd01	= new ArrayList<String>();
		ArrayList<String> TgtDeliveryTypeCd02	= new ArrayList<String>();
		ArrayList<String> TgtDeliveryTypeCd03	= new ArrayList<String>();
		ArrayList<String> TgtDeliveryTypeCd04	= new ArrayList<String>();
		ArrayList<String> TgtDeliveryTypeCd05	= new ArrayList<String>();
		ArrayList<String> TgtDeliTypeName		= new ArrayList<String>();
		ArrayList<String> TgtDeliTypeName02		= new ArrayList<String>();
		ArrayList<String> TgtDeliTypeName03		= new ArrayList<String>();
		ArrayList<String> TgtDeliTypeName04		= new ArrayList<String>();
		ArrayList<String> TgtDeliTypeName05		= new ArrayList<String>();
		
		ArrayList<Integer> TgtStatus			= new ArrayList<Integer>();

		ArrayList<String> TgtDeliName			= new ArrayList<String>();
		ArrayList<String> TgtDeliAdd			= new ArrayList<String>();
		ArrayList<Float> TgtWeight				= new ArrayList<Float>();
		ArrayList<Float> TgtSize				= new ArrayList<Float>();
		ArrayList<Integer> TgtQty				= new ArrayList<Integer>();
		ArrayList<String> TgtSetCourseGpName	= new ArrayList<String>();
		ArrayList<String> TgtSetCourseName		= new ArrayList<String>();
		ArrayList<String> TgtDeliPost			= new ArrayList<String>();
		ArrayList<String> TgtDeliJIS			= new ArrayList<String>();
		ArrayList<Integer> TgtSeq				= new ArrayList<Integer>();
		
		Object[][] Rt	= new Object[0][RtAssortSetMainTgtData().length];
		MaxSeq	= 0;
		
		for(int i=0;i<SetData.length;i++) {
			String GetDeliCd				= (String)SetData[i][T100_OkuriHdRt.ColDeliCd];				//荷届先コード
			String GetDeliDepartmentCd		= (String)SetData[i][T100_OkuriHdRt.ColDeliDepartmentCd];	//部署CD
			float GetTotalWeight			= (float)SetData[i][T100_OkuriHdRt.ColTotalWeight];			//荷物重量(kg)
			float GetTotalSize				= (float)SetData[i][T100_OkuriHdRt.ColTotalSize];				//荷物サイズ
			int GetTotalQty					= (int)SetData[i][T100_OkuriHdRt.ColTotalQty];					//個口数
			String GetCourseGpCd			= (String)SetData[i][ColSourceSetCourseGpCd];				//コースグループコード
			String GetCourseCD				= (String)SetData[i][ColSourceSetCourseCD];					//一次配車コースコード
			int GetCourseCDEda				= (int)SetData[i][ColSourceSetCourseCDEda];					//一次配車コースコード枝番			
			
			String GetDeliveryTypeCd01		= (String)SetData[i][T100_OkuriHdRt.ColDeliveryTypeCd01];	//運送タイプ01
			String GetDeliveryTypeCd02		= (String)SetData[i][T100_OkuriHdRt.ColDeliveryTypeCd02];	//運送タイプ02
			String GetDeliveryTypeCd03		= (String)SetData[i][T100_OkuriHdRt.ColDeliveryTypeCd03];	//運送タイプ03
			String GetDeliveryTypeCd04		= (String)SetData[i][T100_OkuriHdRt.ColDeliveryTypeCd04];	//運送タイプ04
			String GetDeliveryTypeCd05		= (String)SetData[i][T100_OkuriHdRt.ColDeliveryTypeCd05];	//運送タイプ05
			String GetDeliTypeName			= (String)SetData[i][T100_OkuriHdRt.ColDeliTypeName];			//運送タイプ名01
			String GetDeliTypeName02		= (String)SetData[i][T100_OkuriHdRt.ColDeliTypeName02];		//運送タイプ名02
			String GetDeliTypeName03		= (String)SetData[i][T100_OkuriHdRt.ColDeliTypeName03];		//運送タイプ名03
			String GetDeliTypeName04		= (String)SetData[i][T100_OkuriHdRt.ColDeliTypeName04];		//運送タイプ名04
			String GetDeliTypeName05		= (String)SetData[i][T100_OkuriHdRt.ColDeliTypeName05];		//運送タイプ名05
			
			int GetStatus					= (int)SetData[i][T100_OkuriHdRt.ColStatus];					//状況
			
			String GetDeliName01			= (String)SetData[i][T100_OkuriHdRt.ColDeliName01];			//荷届先名01
			String GetDeliName02			= (String)SetData[i][T100_OkuriHdRt.ColDeliName02];			//荷届先名02
			String GetDeliName03			= (String)SetData[i][T100_OkuriHdRt.ColDeliName03];			//荷届先名03
			String GetDeliPost				= (String)SetData[i][T100_OkuriHdRt.ColDeliPost];				//荷届先郵便番号
			String GetDeliAdd01				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd01];			//荷届先住所01
			String GetDeliAdd02				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd02];			//荷届先住所02
			String GetDeliAdd03				= (String)SetData[i][T100_OkuriHdRt.ColDeliAdd03];			//荷届先住所03
			String GetDeliMunicCd			= (String)SetData[i][T100_OkuriHdRt.ColDeliMunicCd];			//荷届先市区町村CD
			String GetCourseGpName			= (String)SetData[i][ColSourceSetCourseGpName];				//コースグループ名
			String GetCourseName			= (String)SetData[i][ColSourceSetCourseName];				//一次配車コース名
			
			String GetClGpCD				= (String)SetData[i][T100_OkuriHdRt.ColClGpCD];				//荷主グループCD
			
			boolean KickFg	= true;
			
			if("".equals(TgtClGpCD)||GetClGpCD.equals(TgtClGpCD)) {
				
			}else {
				KickFg	= false;
			}
			
			String CheckPrefecuturesCd		= "";
			if(2<=GetDeliMunicCd.length()) {
				CheckPrefecuturesCd			= GetDeliMunicCd.substring(0,2);
			}
			if("".equals(TgtPrefecuturesSelect01)&&"".equals(TgtPrefecuturesSelect02)&&"".equals(TgtPrefecuturesSelect03)&&"".equals(TgtPrefecuturesSelect04)&&"".equals(TgtPrefecuturesSelect05)) {
				
			}else {
				if(CheckPrefecuturesCd.equals(TgtPrefecuturesSelect01)||CheckPrefecuturesCd.equals(TgtPrefecuturesSelect02)||CheckPrefecuturesCd.equals(TgtPrefecuturesSelect03)
						||CheckPrefecuturesCd.equals(TgtPrefecuturesSelect04)||CheckPrefecuturesCd.equals(TgtPrefecuturesSelect05)) {
					
				}else {
					KickFg	= false;
				}
			}
			boolean UnHitFg = true;
			if(KickFg) {
				SetData[i][ColSourceSetCourseTgt]		= true;
				if("JIS".equals(GetDeliDepartmentCd)||"".equals(GetDeliCd)) {
					
				}else {
					for(int i01=0;i01<TgtDeliCd.size();i01++) {
						if(TgtDeliCd.get(i01).equals(GetDeliCd)
								&& TgtDeliName.get(i01).equals(GetDeliName01)
								&& TgtDeliAdd.get(i01).equals(GetDeliAdd01+GetDeliAdd02)
								&& TgtSetCourseGpCd.get(i01).equals(GetCourseGpCd)
								&& TgtSetCourseCd.get(i01).equals(GetCourseCD)
								&& TgtSetCourseEda.get(i01)==GetCourseCDEda
								&& TgtDeliveryTypeCd01.get(i01).equals(GetDeliveryTypeCd01)
								&& TgtDeliveryTypeCd02.get(i01).equals(GetDeliveryTypeCd02)
								&& TgtDeliveryTypeCd03.get(i01).equals(GetDeliveryTypeCd03)
								&& TgtDeliveryTypeCd04.get(i01).equals(GetDeliveryTypeCd04)
								&& TgtDeliveryTypeCd05.get(i01).equals(GetDeliveryTypeCd05)
								&& TgtStatus.get(i01)==GetStatus
								) {
							TgtWeight.set(i01,TgtWeight.get(i01)+GetTotalWeight);
							TgtSize.set(i01,TgtSize.get(i01)+GetTotalSize);
							TgtQty.set(i01,TgtQty.get(i01)+GetTotalQty);
							SetData[i][ColSourceSetKey]	= TgtSeq.get(i01);
							
							UnHitFg = false;
							i01=TgtDeliCd.size()+1;
							
						}
					}
				}
				
				if(UnHitFg) {
					MaxSeq	= MaxSeq + 1;
					TgtDeliCd.add(GetDeliCd);
					TgtDeliName.add(GetDeliName01);
					TgtDeliAdd.add(GetDeliAdd01+GetDeliAdd02);
					TgtSetCourseGpCd.add(GetCourseGpCd);
					TgtSetCourseCd.add(GetCourseCD);
					TgtSetCourseEda.add(GetCourseCDEda);
					
					TgtDeliveryTypeCd01.add(GetDeliveryTypeCd01);
					TgtDeliveryTypeCd02.add(GetDeliveryTypeCd02);
					TgtDeliveryTypeCd03.add(GetDeliveryTypeCd03);
					TgtDeliveryTypeCd04.add(GetDeliveryTypeCd04);
					TgtDeliveryTypeCd05.add(GetDeliveryTypeCd05);
					TgtDeliTypeName.add(GetDeliTypeName);
					TgtDeliTypeName02.add(GetDeliTypeName02);
					TgtDeliTypeName03.add(GetDeliTypeName03);
					TgtDeliTypeName04.add(GetDeliTypeName04);
					TgtDeliTypeName05.add(GetDeliTypeName05);
					
					TgtStatus.add(GetStatus);
					
					TgtWeight.add(GetTotalWeight);
					TgtSize.add(GetTotalSize);
					TgtQty.add(GetTotalQty);
					TgtSetCourseGpName.add(GetCourseGpName);
					TgtSetCourseName.add(GetCourseName);
					TgtDeliPost.add(GetDeliPost);
					TgtDeliJIS.add(GetDeliMunicCd);
					TgtSeq.add(MaxSeq);
					
					SetData[i][ColSourceSetKey]	= MaxSeq;
					
				}
			}else {
				SetData[i][ColSourceSetCourseTgt]		= false;
			}
		}
		if(0<TgtDeliCd.size()) {
			Rt	= new Object[TgtDeliCd.size()][RtAssortSetMainTgtData().length];
			for(int i=0;i<TgtDeliCd.size();i++) {
				Rt[i][ColTgtFg]					= false;
				Rt[i][ColTgtDeliCd]				= TgtDeliCd.get(i);
				Rt[i][ColTgtDeliName]				= TgtDeliName.get(i);
				Rt[i][ColTgtDeliAdd]				= TgtDeliAdd.get(i);
				Rt[i][ColTgtWeight]				= String.format("%.2f", TgtWeight.get(i));
				Rt[i][ColTgtSize]					= String.format("%.2f", TgtSize.get(i));
				Rt[i][ColTgtQty]					= TgtQty.get(i);
				Rt[i][ColTgtSetCourseCd]			= TgtSetCourseCd.get(i);
				Rt[i][ColTgtSetCourseName]		= TgtSetCourseName.get(i);
				Rt[i][ColTgtSetCourseEda]		= TgtSetCourseEda.get(i);
				Rt[i][ColTgtSetCourseGpCd]		= TgtSetCourseGpCd.get(i);
				Rt[i][ColTgtSetCourseGpName]		= TgtSetCourseGpName.get(i);
				Rt[i][ColTgtDeliPost]				= TgtDeliPost.get(i);
				Rt[i][ColTgtDeliJIS]				= TgtDeliJIS.get(i);
				Rt[i][ColTgtSeq]					= TgtSeq.get(i);
				Rt[i][ColTgtDeliveryTypeCd01]	= TgtDeliveryTypeCd01.get(i);
				Rt[i][ColTgtDeliTypeName]		= TgtDeliTypeName.get(i);
				Rt[i][ColTgtDeliveryTypeCd02]	= TgtDeliveryTypeCd02.get(i);
				Rt[i][ColTgtDeliTypeName02]		= TgtDeliTypeName02.get(i);
				Rt[i][ColTgtDeliveryTypeCd03]	= TgtDeliveryTypeCd03.get(i);
				Rt[i][ColTgtDeliTypeName03]		= TgtDeliTypeName03.get(i);
				Rt[i][ColTgtDeliveryTypeCd04]	= TgtDeliveryTypeCd04.get(i);
				Rt[i][ColTgtDeliTypeName04]		= TgtDeliTypeName04.get(i);
				Rt[i][ColTgtDeliveryTypeCd05]	= TgtDeliveryTypeCd05.get(i);
				Rt[i][ColTgtDeliTypeName05]		= TgtDeliTypeName05.get(i);
				Rt[i][ColTgtStatus]				= TgtStatus.get(i);
				
				if("".equals(Rt[i][ColTgtSetCourseName])) {
					Rt[i][ColTgtSetCourseName]	= Rt[i][ColTgtSetCourseCd];
				}
			}
		}
		return Rt;
	}
	
	private static Object[][] CourseDeliveryMSTRt(String TgtWhCd,String CourseGpCd){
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
		
		if(null!=TgtWhCd		&& !"".equals(TgtWhCd		)) {SearchWhCd.add(TgtWhCd);}
		if(null!=CourseGpCd		&& !"".equals(CourseGpCd	)) {SearchCourseGpCd.add(CourseGpCd);}
		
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
		return CourseDeliveryMSTRt;
	}
	
	private static Object[][] CourseMSTRt(String TgtWhCd,String CourseGpCd){
		ArrayList<String>SearchWhCd					= new ArrayList<String>();
		ArrayList<String>SearchWHName				= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName			= new ArrayList<String>();
		ArrayList<String>SearchCourseCd				= new ArrayList<String>();
		ArrayList<String>SearchCourseName			= new ArrayList<String>();
		ArrayList<String>SearchDriverWhCd			= new ArrayList<String>();
		ArrayList<String>SearchDriverWhName			= new ArrayList<String>();
		ArrayList<String>SearchDriverCompanyCd		= new ArrayList<String>();
		ArrayList<String>SearchDriverCompanyName	= new ArrayList<String>();
		ArrayList<String>SearchDriverCd				= new ArrayList<String>();
		ArrayList<String>SearchDriverName			= new ArrayList<String>();
		ArrayList<Integer>SearchSetBinNo			= new ArrayList<Integer>();
		ArrayList<String>SearchEntryDateStr			= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd			= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd		= new ArrayList<String>();
		boolean AllSearch	= false;
		
		if(null!=TgtWhCd		&& !"".equals(TgtWhCd		)) {SearchWhCd.add(TgtWhCd);}
		if(null!=CourseGpCd		&& !"".equals(CourseGpCd	)) {SearchCourseGpCd.add(CourseGpCd);}
		
		Object[][] CourseMSTRt	= M100_CourseMSTRt.CourseMSTRt(
				SearchWhCd
				,SearchWHName
				,SearchCourseGpCd
				,SearchCourseGpName
				,SearchCourseCd
				,SearchCourseName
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
				,AllSearch);
		
		return CourseMSTRt;
	}
	
	private static Object[][] CourseGlpMSTRt(String TgtWhCd){
		ArrayList<String>SearchWhCd				= new ArrayList<String>();
		ArrayList<String>SearchWHName			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
		boolean AllSearch = false;
		
		if(null!=TgtWhCd		&& !"".equals(TgtWhCd		)) {SearchWhCd.add(TgtWhCd);}
		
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
		
		return CourseGlpMSTRt;
	}
	
	private static Object[][] OkuriHdRt(String TgtPlandate,String TgtWhCd,ArrayList<String> SearchOkuriNo){
		ArrayList<String> SearchInvoiceWHCD			= new ArrayList<String>();			//倉庫CD
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();			//荷主グループCD
		ArrayList<String> SearchClCd				= new ArrayList<String>();			//荷主CD
		//ArrayList<String> SearchOkuriNo				= new ArrayList<String>();			//送り状番号
		ArrayList<String> SearchClDeliNo			= new ArrayList<String>();			//荷主管理番号
		ArrayList<String> SearchPickupWhCd			= new ArrayList<String>();			//集荷倉庫CD
		ArrayList<String> SearchPurposeFG			= new ArrayList<String>();			//目的フラグ
		ArrayList<String> SearchPlanDateStr			= new ArrayList<String>();			//出荷予定日開始
		ArrayList<String> SearchShipDateStr			= new ArrayList<String>();			//出荷実績日開始
		ArrayList<String> SearchSPPlanDateStr		= new ArrayList<String>();			//着日指定開始
		ArrayList<String> SearchSPDateStr			= new ArrayList<String>();			//着日実績開始
		
		ArrayList<String> SearchPlanDateEnd			= new ArrayList<String>();			//出荷予定日終了
		ArrayList<String> SearchShipDateEnd			= new ArrayList<String>();			//出荷実績日終了
		ArrayList<String> SearchSPPlanDateEnd		= new ArrayList<String>();			//着日指定終了
		ArrayList<String> SearchSPDateEnd			= new ArrayList<String>();			//着日実績終了
		
		ArrayList<Float> SearchTotalWeightMin		= new ArrayList<Float>();			//荷物重量(kg)最小
		ArrayList<Float> SearchTotalSizeMin			= new ArrayList<Float>();			//荷物サイズ最小
		ArrayList<Integer> SearchTotalQtyMin		= new ArrayList<Integer>();			//個口数最小
		
		ArrayList<Float> SearchTotalWeightMax		= new ArrayList<Float>();			//荷物重量(kg)最大
		ArrayList<Float> SearchTotalSizeMax			= new ArrayList<Float>();			//荷物サイズ最大
		ArrayList<Integer> SearchTotalQtyMax		= new ArrayList<Integer>();			//個口数最大
		
		ArrayList<String> SearchDeliveryTypeCd01	= new ArrayList<String>();			//運送タイプ01
		ArrayList<String> SearchDeliveryTypeCd02	= new ArrayList<String>();			//運送タイプ02
		ArrayList<String> SearchDeliveryTypeCd03	= new ArrayList<String>();			//運送タイプ03
		ArrayList<String> SearchDeliveryTypeCd04	= new ArrayList<String>();			//運送タイプ04
		ArrayList<String> SearchDeliveryTypeCd05	= new ArrayList<String>();			//運送タイプ05
		
		ArrayList<Integer> SearchCodFG				= new ArrayList<Integer>();			//代引区分
		ArrayList<Integer> SearchCodPayTotalMin		= new ArrayList<Integer>();			//代引収受金額合計最小
		ArrayList<Integer> SearchCodPayTotalMax		= new ArrayList<Integer>();			//代引収受金額合計最大
		
		ArrayList<Integer> SearchChildrenFG			= new ArrayList<Integer>();			//子伝票区分
		ArrayList<String> SearchParentOkuriNo		= new ArrayList<String>();			//親伝票番号
		
		ArrayList<String> SearchNiokuriCd			= new ArrayList<String>();			//荷送人CD
		ArrayList<String> SearchNiokuriDepartmentCd	= new ArrayList<String>();			//荷送人部署CD
		ArrayList<String> SearchNiokuriName			= new ArrayList<String>();			//荷送人名称
		ArrayList<String> SearchNiokuriPost			= new ArrayList<String>();			//荷送人郵便番号
		ArrayList<String> SearchNiokuriAdd			= new ArrayList<String>();			//荷送人住所
		ArrayList<String> SearchNioKuriTel			= new ArrayList<String>();			//荷送人Tel
		ArrayList<String> SearchNioKuriFax			= new ArrayList<String>();			//荷送人Fax
		ArrayList<String> SearchNioKuriMail			= new ArrayList<String>();			//荷送人Mail
		ArrayList<String> SearchNiokuriMunicCd		= new ArrayList<String>();			//荷送人市区町村CD
		
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();			//届先CD
		ArrayList<String> SearchClDeliCd			= new ArrayList<String>();			//荷主届先CD
		ArrayList<String> SearchDeliDepartmentCd	= new ArrayList<String>();			//届先部署CD
		ArrayList<String> SearchDeliName			= new ArrayList<String>();			//届先名称
		ArrayList<String> SearchDeliPost			= new ArrayList<String>();			//届先郵便番号
		ArrayList<String> SearchDeliAdd				= new ArrayList<String>();			//届先住所
		ArrayList<String> SearchDeliTel				= new ArrayList<String>();			//届先Tel
		ArrayList<String> SearchDeliFax				= new ArrayList<String>();			//届先Fax
		ArrayList<String> SearchDeliMail			= new ArrayList<String>();			//届先Mail
		ArrayList<String> SearchDeliMunicCd			= new ArrayList<String>();			//届先市区町村CD
		
		ArrayList<String> SearchCom					= new ArrayList<String>();			//コメント
		ArrayList<Integer> SearchStatus				= new ArrayList<Integer>();			//運送ステータス
		
		ArrayList<Integer> SearchFeeFixFG			= new ArrayList<Integer>();			//運賃確定フラグ
		ArrayList<Integer> SearchReceiptStampFG		= new ArrayList<Integer>();			//受領印フラグ
		ArrayList<Integer> SearchInvoiceStatus		= new ArrayList<Integer>();			//請求ステータス
		
		ArrayList<Integer> SearchWithOutTaxTotalMin	= new ArrayList<Integer>();			//税別運賃合計最小
		ArrayList<Integer> SearchTotalFeeMin		= new ArrayList<Integer>();			//税込運賃合計税込運賃合計
		ArrayList<String> SearchFeeFixDateStr		= new ArrayList<String>();			//運賃確定日時開始
		ArrayList<String> SearchReceiptStampDateStr	= new ArrayList<String>();			//受領印日時開始
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();			//更新日終了
		
		ArrayList<Integer> SearchWithOutTaxTotalMax	= new ArrayList<Integer>();			//税別運賃合計最大
		ArrayList<Integer> SearchTotalFeeMax		= new ArrayList<Integer>();			//税込運賃合計最大
		ArrayList<String> SearchFeeFixDateEnd		= new ArrayList<String>();			//運賃確定日時終了
		ArrayList<String> SearchReceiptStampDateEnd	= new ArrayList<String>();			//受領印日時終了
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();			//更新日終了
		
		ArrayList<String> SearchEntryUser			= new ArrayList<String>();			//登録者
		ArrayList<String> SearchUpdateUser			= new ArrayList<String>();			//更新者
		ArrayList<String> SearchEntryPG				= new ArrayList<String>();			//登録プログラム
		ArrayList<String> SearchUpdatePG			= new ArrayList<String>();			//更新プログラム
		ArrayList<String> SearchUseFeeBasePtCd		= new ArrayList<String>();			//運転計算タリフ
		ArrayList<Integer> SearchWmsStatus			= new ArrayList<Integer>();			//倉庫出荷ステータス
		ArrayList<String> SearchWmsShipDateStr		= new ArrayList<String>();			//倉庫出荷日時開始
		ArrayList<String> SearchWmsShipDateEnd		= new ArrayList<String>();			//倉庫出荷日時終了
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();			//配車コースグループコード
		ArrayList<String> SearchCourseCD			= new ArrayList<String>();			//配車コースコード
		ArrayList<Integer> SearchCourseCDEda		= new ArrayList<Integer>();			//配車コースコード枝番
		ArrayList<String> SearchPitGrp				= new ArrayList<String>();			//荷物払出ピットグループ
		ArrayList<String> SearchPit					= new ArrayList<String>();			//荷物払出ピット
		
		ArrayList<String> SearchMsItemCd			= new ArrayList<String>();			//商品CD
		ArrayList<String> SearchMsItemName			= new ArrayList<String>();			//商品名
		
		ArrayList<String> SearchClItemCd			= new ArrayList<String>();			//荷主商品CD
		
		ArrayList<String> SearchMsCategoryCd		= new ArrayList<String>();			//カテゴリCD
		ArrayList<String> SearchMsCategoryName		= new ArrayList<String>();			//カテゴリ名
		ArrayList<String> SearchMsTildFG			= new ArrayList<String>();			//温度区分
		ArrayList<String> SearchMsTildName			= new ArrayList<String>();			//温度区分名
		
		ArrayList<String> SearchMsLot				= new ArrayList<String>();			//ロット指定
		ArrayList<String> SearchMsExpDateStr		= new ArrayList<String>();			//賞味期限指定開始
		ArrayList<String> SearchMsExpDateEnd		= new ArrayList<String>();			//賞味期限指定終了
		ArrayList<Integer> SearchMsPackingType		= new ArrayList<Integer>();			//荷姿タイプ
		boolean AllSearch = false;
		
		boolean KickFg	= false;
		if(null!=TgtPlandate	&& !"".equals(TgtPlandate	)) {SearchPlanDateStr.add(TgtPlandate);SearchPlanDateEnd.add(TgtPlandate);	KickFg	= true;}
		if(null!=TgtWhCd		&& !"".equals(TgtWhCd		)) {SearchInvoiceWHCD.add(TgtWhCd);	KickFg	= true;}
		if(KickFg) {
			SearchStatus.add(0);
			SearchStatus.add(1);
		}
		
		Object[][] OkuriHdRt	= T100_OkuriHdRt.OkuriHdRt(
					SearchInvoiceWHCD,			//倉庫CD
					SearchClGpCD,				//荷主グループCD
					SearchClCd,					//荷主CD
					SearchOkuriNo,				//送り状番号
					SearchClDeliNo,				//荷主管理番号
					SearchPickupWhCd,			//集荷倉庫CD
					SearchPurposeFG,			//目的フラグ
					SearchPlanDateStr,			//出荷予定日開始
					SearchShipDateStr,			//出荷実績日開始
					SearchSPPlanDateStr,		//着日指定開始
					SearchSPDateStr,			//着日実績開始
					
					SearchPlanDateEnd,			//出荷予定日終了
					SearchShipDateEnd,			//出荷実績日終了
					SearchSPPlanDateEnd,		//着日指定終了
					SearchSPDateEnd,			//着日実績終了
					
					SearchTotalWeightMin,		//荷物重量(kg)最小
					SearchTotalSizeMin,			//荷物サイズ最小
					SearchTotalQtyMin,			//個口数最小
					
					SearchTotalWeightMax,		//荷物重量(kg)最大
					SearchTotalSizeMax,			//荷物サイズ最大
					SearchTotalQtyMax,			//個口数最大
					
					SearchDeliveryTypeCd01,		//運送タイプ01
					SearchDeliveryTypeCd02,		//運送タイプ02
					SearchDeliveryTypeCd03,		//運送タイプ03
					SearchDeliveryTypeCd04,		//運送タイプ04
					SearchDeliveryTypeCd05,		//運送タイプ05
					
					SearchCodFG,				//代引区分
					SearchCodPayTotalMin,		//代引収受金額合計最小
					SearchCodPayTotalMax,		//代引収受金額合計最大
					
					SearchChildrenFG,			//子伝票区分
					SearchParentOkuriNo,		//親伝票番号
					
					SearchNiokuriCd,			//荷送人CD
					SearchNiokuriDepartmentCd,	//荷送人部署CD
					SearchNiokuriName,			//荷送人名称
					SearchNiokuriPost,			//荷送人郵便番号
					SearchNiokuriAdd,			//荷送人住所
					SearchNioKuriTel,			//荷送人Tel
					SearchNioKuriFax,			//荷送人Fax
					SearchNioKuriMail,			//荷送人Mail
					SearchNiokuriMunicCd,		//荷送人市区町村CD
					
					SearchDeliCd,				//届先CD
					SearchClDeliCd,				//荷主届先CD
					SearchDeliDepartmentCd,		//届先部署CD
					SearchDeliName,				//届先名称
					SearchDeliPost,				//届先郵便番号
					SearchDeliAdd,				//届先住所
					SearchDeliTel,				//届先Tel
					SearchDeliFax,				//届先Fax
					SearchDeliMail,				//届先Mail
					SearchDeliMunicCd,			//届先市区町村CD
					
					SearchCom,					//コメント
					SearchStatus,				//運送ステータス
					
					SearchFeeFixFG,				//運賃確定フラグ
					SearchReceiptStampFG,		//受領印フラグ
					SearchInvoiceStatus,		//請求ステータス
					
					SearchWithOutTaxTotalMin,	//税別運賃合計最小
					SearchTotalFeeMin,			//税込運賃合計最小
					SearchFeeFixDateStr,		//運賃確定日時開始
					SearchReceiptStampDateStr,	//受領印日時開始
					SearchEntryDateStr,			//登録日開始
					SearchUpdateDateStr,		//更新日開始
					
					SearchWithOutTaxTotalMax,	//税別運賃合計最大
					SearchTotalFeeMax,			//税込運賃合計最大
					SearchFeeFixDateEnd,		//運賃確定日時終了
					SearchReceiptStampDateEnd,	//受領印日時終了
					SearchEntryDateEnd,			//登録日終了
					SearchUpdateDateEnd,		//更新日終了
					
					SearchEntryUser,			//登録者
					SearchUpdateUser,			//更新者
					SearchEntryPG,				//登録プログラム
					SearchUpdatePG,				//更新プログラム
					SearchUseFeeBasePtCd,		//運転計算タリフ
					SearchWmsStatus,			//倉庫出荷ステータス
					SearchWmsShipDateStr,		//倉庫出荷日時開始
					SearchWmsShipDateEnd,		//倉庫出荷日時終了
					SearchCourseGpCd,			//配車コースグループコード
					SearchCourseCD,				//配車コースコード
					SearchCourseCDEda,			//配車コースコード枝番
					SearchPitGrp,				//荷物払出ピットグループ
					SearchPit,					//荷物払出ピット
					
					SearchMsItemCd,				//商品CD
					SearchMsItemName,			//商品名
					
					SearchClItemCd,				//荷主商品CD
					
					SearchMsCategoryCd,			//カテゴリCD
					SearchMsCategoryName,		//カテゴリ名
					SearchMsTildFG,				//温度区分
					SearchMsTildName,			//温度区分名
					
					SearchMsLot,				//ロット指定
					SearchMsExpDateStr,			//賞味期限指定開始
					SearchMsExpDateEnd,			//賞味期限指定終了
					SearchMsPackingType,		//荷姿タイプ
					AllSearch);
		
		return OkuriHdRt;
	}
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\Haisya";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\Haisya\\AssortSet";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\Haisya\\AssortSet\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\Haisya\\AssortSet\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\Haisya\\AssortSet\\Err";
		
		String ErrFP = FLD_PATH+"\\ERR"+NowDTM+".txt";
		
		B100_TextExport.txt_exp2(ErrMsg, ErrFP,"UTF-8");
		
		//古いエラーデータ削除
		B100_FolderCheck.ToolsOldFileDeleteWhereFileName(FLD_PATH ,"ERR",B100_DefaultVariable.ErrTxtDelete);
		
		//ファイル開く
		File file = new File(ErrFP);
		Desktop desktop = Desktop.getDesktop();
		try {
			desktop.open(file);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
	}
	
}