import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_CourseDeliveryMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseDeliveryMstSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		Object[][] DefinitionRt	= M100_CourseDeliveryMSTRt.DefinitionRt();
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,750,"Corgi00コース配送先検索　WM100_CourseDeliveryMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース配送先検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		JLabel LB_SearchWhCd					= B100_FrameParts.JLabelSet(	  0, 25,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchWhCd][5]				+":",	11,1);
		JLabel LB_SearchCourseGpCd				= B100_FrameParts.JLabelSet(	  0, 50,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchCourseGpCd][5]			+":",	11,1);
		JLabel LB_SearchCourseGpName			= B100_FrameParts.JLabelSet(	  0, 75,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchCourseGpName][5]		+":",	11,1);
		JLabel LB_SearchCourseCd				= B100_FrameParts.JLabelSet(	  0,100,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchCourseCd][5]			+":",	11,1);
		JLabel LB_SearchCourseName				= B100_FrameParts.JLabelSet(	  0,125,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchCourseName][5]			+":",	11,1);
		JLabel LB_SearchDeliCd					= B100_FrameParts.JLabelSet(	  0,150,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDeliCd][5]				+":",	11,1);
		JLabel LB_SearchDeliName				= B100_FrameParts.JLabelSet(	  0,175,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDeliName][5]			+":",	11,1);
		
		JLabel LB_SearchCourseOrder				= B100_FrameParts.JLabelSet(	320, 25,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchCourseOrderMin][5]		+":",	11,1);
		JLabel LB_SearchDriverWhCd				= B100_FrameParts.JLabelSet(	320, 50,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDriverWhCd][5]			+":",	11,1);
		JLabel LB_SearchDriverCompanyCd			= B100_FrameParts.JLabelSet(	320, 75,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDriverCompanyCd][5]	+":",	11,1);
		JLabel LB_SearchDriverCompanyName		= B100_FrameParts.JLabelSet(	320,100,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDriverCompanyName][5]	+":",	11,1);
		JLabel LB_SearchDriverCd				= B100_FrameParts.JLabelSet(	320,125,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDriverCd][5]			+":",	11,1);
		JLabel LB_SearchDriverName				= B100_FrameParts.JLabelSet(	320,150,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchDriverName][5]			+":",	11,1);
		JLabel LB_SearchSetBinNo				= B100_FrameParts.JLabelSet(	320,175,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchSetBinNo][5]			+":",	11,1);
		
		JLabel LB_SearchEntryDate				= B100_FrameParts.JLabelSet(	640, 25,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchEntryDateStr][5]		+":",	11,1);
		JLabel LB_SearchUpdateDate				= B100_FrameParts.JLabelSet(	640, 50,120,20,(String)DefinitionRt[M100_CourseDeliveryMSTRt.ColSearchUpdateDateEnd][5]		+":",	11,1);
		
		final JComboBox  TB_SearchWhCd						= B100_FrameParts.JComboBoxSet( 	120, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchCourseGpCd				= B100_FrameParts.JTextFieldSet(	120, 50,100,20,"",11,0);
		final JTextField TB_SearchCourseGpName				= B100_FrameParts.JTextFieldSet(	120, 75,100,20,"",11,0);
		final JTextField TB_SearchCourseCd					= B100_FrameParts.JTextFieldSet(	120,100,100,20,"",11,0);
		final JTextField TB_SearchCourseName				= B100_FrameParts.JTextFieldSet(	120,125,100,20,"",11,0);
		final JTextField TB_SearchDeliCd					= B100_FrameParts.JTextFieldSet(	120,150,100,20,"",11,0);
		final JTextField TB_SearchDeliName					= B100_FrameParts.JTextFieldSet(	120,175,100,20,"",11,0);
		
		final JTextField TB_SearchCourseOrderMin			= B100_FrameParts.JFormattedTextFieldSet(440, 25, 60,20,"",10,2,"####");
		final JTextField TB_SearchCourseOrderMax			= B100_FrameParts.JFormattedTextFieldSet(520, 25, 60,20,"",10,2,"####");
		final JComboBox  TB_SearchDriverWhCd				= B100_FrameParts.JComboBoxSet( 	440, 50,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchDriverCompanyCd			= B100_FrameParts.JTextFieldSet(	440, 75,100,20,"",11,0);
		final JTextField TB_SearchDriverCompanyName			= B100_FrameParts.JTextFieldSet(	440,100,100,20,"",11,0);
		final JTextField TB_SearchDriverCd					= B100_FrameParts.JTextFieldSet(	440,125,100,20,"",11,0);
		final JTextField TB_SearchDriverName				= B100_FrameParts.JTextFieldSet(	440,150,100,20,"",11,0);
		final JFormattedTextField TB_SearchSetBinNo			= B100_FrameParts.JFormattedTextFieldSet(440,175, 60,20,"",10,2,"####");
		
		final JFormattedTextField TB_SearchEntryDateStr		= B100_FrameParts.JFormattedTextFieldSet(760, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchEntryDateEnd		= B100_FrameParts.JFormattedTextFieldSet(930, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
	 	final JFormattedTextField TB_SearchUpdateDateStr	= B100_FrameParts.JFormattedTextFieldSet(760, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
	 	final JFormattedTextField TB_SearchUpdateDateEnd	= B100_FrameParts.JFormattedTextFieldSet(930, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		
	 	JLabel LB2_SearchCourseGpCd				= B100_FrameParts.JLabelSet(	220, 50, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
		JLabel LB2_SearchCourseGpName			= B100_FrameParts.JLabelSet(	220, 75, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchCourseCd				= B100_FrameParts.JLabelSet(	220,100, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
		JLabel LB2_SearchCourseName				= B100_FrameParts.JLabelSet(	220,125, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDeliCd					= B100_FrameParts.JLabelSet(	220,150, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
		JLabel LB2_SearchDeliName				= B100_FrameParts.JLabelSet(	220,175, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		
	 	JLabel LB2_SearchCourseOrder			= B100_FrameParts.JLabelSet(	500, 25, 20,20,B100_DefaultVariable.SearchFromTo 	,11,2);
		JLabel LB2_SearchDriverCompanyCd		= B100_FrameParts.JLabelSet(	540, 75, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
		JLabel LB2_SearchDriverCompanyName		= B100_FrameParts.JLabelSet(	540,100, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDriverCd				= B100_FrameParts.JLabelSet(	540,125, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
		JLabel LB2_SearchDriverName				= B100_FrameParts.JLabelSet(	540,150, 60,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchSetBinNo				= B100_FrameParts.JLabelSet(	500,175, 60,20,B100_DefaultVariable.SearchExact  	,11,0);
	 	
	 	JLabel LB2_SearchEntryDate				= B100_FrameParts.JLabelSet(	910, 25,20,20,B100_DefaultVariable.SearchFromTo ,10,2);
		JLabel LB2_SearchUpdateDate				= B100_FrameParts.JLabelSet(	910, 50,20,20,B100_DefaultVariable.SearchFromTo ,10,2);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		//検索・条件クリア
		JButton SearchCrearBtn  = B100_FrameParts.BtnSet(760, 75,100,20,"条件クリア",10);
        JButton SearchBtn       = B100_FrameParts.BtnSet(760,175,100,20,"検索",11);
        
        PN_Search.add(SearchCrearBtn);
        PN_Search.add(SearchBtn);
	 	
	 	JButton TB_SearchEntryDateStrAfterBtn   	= B100_FrameParts.BtnSet( 870, 25,40,10,"▲",6);
        JButton TB_SearchEntryDateEndAfterBtn   	= B100_FrameParts.BtnSet(1040, 25,40,10,"▲",6);
        JButton TB_SearchUpdateDateStrAfterBtn   	= B100_FrameParts.BtnSet( 870, 50,40,10,"▲",6);
        JButton TB_SearchUpdateDateEndAfterBtn   	= B100_FrameParts.BtnSet(1040, 50,40,10,"▲",6);
        
        JButton TB_SearchEntryDateStrBeforeBtn   	= B100_FrameParts.BtnSet( 870, 35,40,10,"▼",6);
        JButton TB_SearchEntryDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1040, 35,40,10,"▼",6);
        JButton TB_SearchUpdateDateStrBeforeBtn   	= B100_FrameParts.BtnSet( 870, 60,40,10,"▼",6);
        JButton TB_SearchUpdateDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1040, 60,40,10,"▼",6);
        
        PN_Search.add(TB_SearchEntryDateStrAfterBtn);
        PN_Search.add(TB_SearchEntryDateEndAfterBtn);
        PN_Search.add(TB_SearchUpdateDateStrAfterBtn);
        PN_Search.add(TB_SearchUpdateDateEndAfterBtn);
        
        PN_Search.add(TB_SearchEntryDateStrBeforeBtn);
        PN_Search.add(TB_SearchEntryDateEndBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateStrBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateEndBeforeBtn);
        
        TB_SearchEntryDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchEntryDateStr);
			}
		});
        TB_SearchEntryDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchEntryDateEnd);
			}
		});
        TB_SearchUpdateDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchUpdateDateStr);
			}
		});
        TB_SearchUpdateDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateTimeSet(TB_SearchUpdateDateEnd);
			}
		});
        
        TB_SearchEntryDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchEntryDateStr);
			}
		});
        TB_SearchEntryDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchEntryDateEnd);
			}
		});
        TB_SearchUpdateDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchUpdateDateStr);
			}
		});
        TB_SearchUpdateDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateTimeSet(TB_SearchUpdateDateEnd);
			}
		});
	 	
		PN_Search.add(LB_SearchWhCd);
		PN_Search.add(LB_SearchCourseGpCd);
		PN_Search.add(LB_SearchCourseGpName);
		PN_Search.add(LB_SearchCourseCd);
		PN_Search.add(LB_SearchCourseName);
		PN_Search.add(LB_SearchDeliCd);
		PN_Search.add(LB_SearchDeliName);
		
		PN_Search.add(LB_SearchCourseOrder);
		PN_Search.add(LB_SearchDriverWhCd);
		PN_Search.add(LB_SearchDriverCompanyCd);
		PN_Search.add(LB_SearchDriverCompanyName);
		PN_Search.add(LB_SearchDriverCd);
		PN_Search.add(LB_SearchDriverName);
		PN_Search.add(LB_SearchSetBinNo);
		
		PN_Search.add(LB_SearchEntryDate);
		PN_Search.add(LB_SearchUpdateDate);
		
		
		PN_Search.add(TB_SearchWhCd);
		PN_Search.add(TB_SearchCourseGpCd);
		PN_Search.add(TB_SearchCourseGpName);
		PN_Search.add(TB_SearchCourseCd);
		PN_Search.add(TB_SearchCourseName);
		PN_Search.add(TB_SearchDeliCd);
		PN_Search.add(TB_SearchDeliName);
		
		PN_Search.add(TB_SearchCourseOrderMin);
		PN_Search.add(TB_SearchCourseOrderMax);
		PN_Search.add(TB_SearchDriverWhCd);
		PN_Search.add(TB_SearchDriverCompanyCd);
		PN_Search.add(TB_SearchDriverCompanyName);
		PN_Search.add(TB_SearchDriverCd);
		PN_Search.add(TB_SearchDriverName);
		PN_Search.add(TB_SearchSetBinNo);
		
		PN_Search.add(TB_SearchEntryDateStr);
		PN_Search.add(TB_SearchEntryDateEnd);
		PN_Search.add(TB_SearchUpdateDateStr);
		PN_Search.add(TB_SearchUpdateDateEnd);
		
		
		PN_Search.add(LB2_SearchCourseGpCd);
		PN_Search.add(LB2_SearchCourseGpName);
		PN_Search.add(LB2_SearchCourseCd);
		PN_Search.add(LB2_SearchCourseName);
		PN_Search.add(LB2_SearchDeliCd);
		PN_Search.add(LB2_SearchDeliName);
		
		PN_Search.add(LB2_SearchCourseOrder);
		PN_Search.add(LB2_SearchDriverCompanyCd);
		PN_Search.add(LB2_SearchDriverCompanyName);
		PN_Search.add(LB2_SearchDriverCd);
		PN_Search.add(LB2_SearchDriverName);
		PN_Search.add(LB2_SearchSetBinNo);
		PN_Search.add(LB2_SearchCourseOrder);
		
		PN_Search.add(LB2_SearchEntryDate);
		PN_Search.add(LB2_SearchUpdateDate);
		
		Object[][] RtCourseDeliveryMSTRt	= M100_CourseDeliveryMSTRt.RtCourseDeliveryMSTRt();
		
		String[] columnNames01 = new String[RtCourseDeliveryMSTRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtCourseDeliveryMSTRt.length;i++) {
			columnNames01[1+(int)RtCourseDeliveryMSTRt[i][1]] = ""+RtCourseDeliveryMSTRt[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;
		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtCourseDeliveryMSTRt.length;i++) {
			if("int".equals((String)RtCourseDeliveryMSTRt[i][2])||"float".equals((String)RtCourseDeliveryMSTRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtCourseDeliveryMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtCourseDeliveryMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,260,1160,345,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(			 10,660,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		JLabel LB_RenewBtn  = B100_FrameParts.JLabelSet(	130,640,100,20,"チェック行を" ,11,2);
		main_fm.add(LB_RenewBtn);
		
		//修正ボタン
		JButton RenewBtn = B100_FrameParts.BtnSet(			130,660,100,20,"修正",11);
		main_fm.add(RenewBtn);
		
		//新規登録ボタン
		JButton CreateBtn = B100_FrameParts.BtnSet(		250,660,100,20,"新規登録",11);
		main_fm.add(CreateBtn);

		//Excelボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(			370,660,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		//Excel取込ボタン
		JButton ExcelEntryBtn = B100_FrameParts.BtnSet(	490,660,100,20,"Excel取込",11);
		main_fm.add(ExcelEntryBtn);
		
		main_fm.setVisible(true);
		
		RenewFg = true;
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					String GetSearchWhCd				= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchWhCd.getSelectedIndex()]);
					String GetSearchCourseGpCd			= TB_SearchCourseGpCd.getText();
					String GetSearchCourseGpName		= TB_SearchCourseGpName.getText();
					String GetSearchCourseCd			= TB_SearchCourseCd.getText();
					String GetSearchCourseName			= TB_SearchCourseName.getText();
					String GetSearchDeliCd				= TB_SearchDeliCd.getText();
					String GetSearchDeliName			= TB_SearchDeliName.getText();
					
					String GetSearchCourseOrderMin		= TB_SearchCourseOrderMin.getText();
					String GetSearchCourseOrderMax		= TB_SearchCourseOrderMax.getText();
					String GetSearchDriverWhCd			= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchDriverWhCd.getSelectedIndex()]);
					String GetSearchDriverCompanyCd	= TB_SearchDriverCompanyCd.getText();
					String GetSearchDriverCompanyName	= TB_SearchDriverCompanyName.getText();
					String GetSearchDriverCd			= TB_SearchDriverCd.getText();
					String GetSearchDriverName			= TB_SearchDriverName.getText();
					String GetSearchSetBinNo			= TB_SearchSetBinNo.getText();
					
					String GetSearchEntryDateStr		= TB_SearchEntryDateStr.getText();
					String GetSearchEntryDateEnd		= TB_SearchEntryDateEnd.getText();
					String GetSearchUpdateDateStr		= TB_SearchUpdateDateStr.getText();
					String GetSearchUpdateDateEnd		= TB_SearchUpdateDateEnd.getText();
					
					Object[][] CourseDeliveryMSTRt	= CourseDeliveryMSTRt(
							GetSearchWhCd,
							GetSearchCourseGpCd,
							GetSearchCourseGpName,
							GetSearchCourseCd,
							GetSearchCourseName,
							GetSearchDeliCd,
							GetSearchDeliName,
							
							GetSearchCourseOrderMin,
							GetSearchCourseOrderMax,
							GetSearchDriverWhCd,
							GetSearchDriverCompanyCd,
							GetSearchDriverCompanyName,
							GetSearchDriverCd,
							GetSearchDriverName,
							GetSearchSetBinNo,
							
							GetSearchEntryDateStr,
							GetSearchEntryDateEnd,
							GetSearchUpdateDateStr,
							GetSearchUpdateDateEnd
							);
					
					for(int i=0;i<CourseDeliveryMSTRt.length;i++) {
						Object[] SetOb = new Object[CourseDeliveryMSTRt[i].length+1];
						SetOb[0]	= false;
						for(int i01=0;i01<CourseDeliveryMSTRt[i].length;i01++) {
							SetOb[i01+1]	= CourseDeliveryMSTRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					
					RenewFg = true;
				}
			}
		});
		
		
		//条件クリアボタン押下時の挙動
		SearchCrearBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
					TB_SearchCourseGpCd.setText("");
					TB_SearchCourseGpName.setText("");
					TB_SearchCourseCd.setText("");
					TB_SearchCourseName.setText("");
					TB_SearchDeliCd.setText("");
					TB_SearchDeliName.setText("");
					
					TB_SearchCourseOrderMin.setText("");
					TB_SearchCourseOrderMax.setText("");
					TB_SearchDriverWhCd.setSelectedIndex(0);
					TB_SearchDriverCompanyCd.setText("");
					TB_SearchDriverCompanyName.setText("");
					TB_SearchDriverCd.setText("");
					TB_SearchDriverName.setText("");
					TB_SearchSetBinNo.setText("");
					
					TB_SearchEntryDateStr.setText("");
					TB_SearchEntryDateEnd.setText("");
				 	TB_SearchUpdateDateStr.setText("");
				 	TB_SearchUpdateDateEnd.setText("");
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//修正ボタン押下時の挙動
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					boolean KickFg = false;
					String WhCd			= "";
					String CourseGpCd	= "";
					String CourseCd		= "";
					String DeliCd		= "";
					
					int row_count = MainFmTableModel.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							KickFg = true;
							WhCd		= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseDeliveryMSTRt.ColWhCd);
							CourseGpCd	= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseDeliveryMSTRt.ColCourseGpCd);
							CourseCd	= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseDeliveryMSTRt.ColCourseCd);
							DeliCd		= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseDeliveryMSTRt.ColDeliCd);
							
						}
					}
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CourseDeliveryMst_01_RenewAndCreate.CourseDeliveryMstRenewAndCreate(0,0,WhCd,CourseGpCd,CourseCd,DeliCd);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//新規登録ボタン押下時の挙動
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String WhCd			= "";
					String CourseGpCd	= "";
					String CourseCd		= "";
					String DeliCd		= "";
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					WM100_CourseDeliveryMst_01_RenewAndCreate.CourseDeliveryMstRenewAndCreate(0,0,WhCd,CourseGpCd,CourseCd,DeliCd);
					
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン押下時の挙動
		ExcelEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String MSG = "エクセルファイル選択";
					String[] file_type = {".xlsx"};
					String file_type_name = "エクセルファイル";
					String Selected = B100_FileSelect.FileSelect(MSG,file_type,file_type_name);
					
					if(null!=Selected && !Selected.equals(Selected.replace(".xlsx", ""))) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CourseDeliveryMst_02_ExcelEntry.CourseDeliveryMstExcelEntry(0,0,Selected);
					}
					
					RenewFg = true;
				}
			}
		});

		//チェックボックス操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = MainFmTableModel.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							MainFmTableModel.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","コース配送先マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","コース配送先マスタ検索結果",tb01);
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
				A00001_MstMain.MstMain(0, 0);
			}
		});
	}
	
	private static Object[][] CourseDeliveryMSTRt(
			String GetSearchWhCd,
			String GetSearchCourseGpCd,
			String GetSearchCourseGpName,
			String GetSearchCourseCd,
			String GetSearchCourseName,
			String GetSearchDeliCd,
			String GetSearchDeliName,
			
			String GetSearchCourseOrderMin,
			String GetSearchCourseOrderMax,
			String GetSearchDriverWhCd,
			String GetSearchDriverCompanyCd,
			String GetSearchDriverCompanyName,
			String GetSearchDriverCd,
			String GetSearchDriverName,
			String GetSearchSetBinNo,
			
			String GetSearchEntryDateStr,
			String GetSearchEntryDateEnd,
			String GetSearchUpdateDateStr,
			String GetSearchUpdateDateEnd
			){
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
		boolean AllSearch	 = true;
		
		GetSearchWhCd				= B100_TextControl.Trim(GetSearchWhCd);
		GetSearchCourseGpCd			= B100_TextControl.Trim(GetSearchCourseGpCd);
		GetSearchCourseGpName		= B100_TextControl.Trim(GetSearchCourseGpName);
		GetSearchCourseCd			= B100_TextControl.Trim(GetSearchCourseCd);
		GetSearchCourseName			= B100_TextControl.Trim(GetSearchCourseName);
		GetSearchDeliCd				= B100_TextControl.Trim(GetSearchDeliCd);
		GetSearchDeliName			= B100_TextControl.Trim(GetSearchDeliName);
		
		GetSearchCourseOrderMin		= B100_TextControl.Trim(GetSearchCourseOrderMin);
		GetSearchCourseOrderMax		= B100_TextControl.Trim(GetSearchCourseOrderMax);
		GetSearchDriverWhCd			= B100_TextControl.Trim(GetSearchDriverWhCd);
		GetSearchDriverCompanyCd	= B100_TextControl.Trim(GetSearchDriverCompanyCd);
		GetSearchDriverCompanyName	= B100_TextControl.Trim(GetSearchDriverCompanyName);
		GetSearchDriverCd			= B100_TextControl.Trim(GetSearchDriverCd);
		GetSearchDriverName			= B100_TextControl.Trim(GetSearchDriverName);
		GetSearchSetBinNo			= B100_TextControl.Trim(GetSearchSetBinNo);
		
		GetSearchEntryDateStr		= B100_TextControl.Trim(GetSearchEntryDateStr);
		GetSearchEntryDateEnd		= B100_TextControl.Trim(GetSearchEntryDateEnd);
		GetSearchUpdateDateStr		= B100_TextControl.Trim(GetSearchUpdateDateStr);
		GetSearchUpdateDateEnd		= B100_TextControl.Trim(GetSearchUpdateDateEnd);
		
		if(!"".equals(GetSearchWhCd					)){SearchWhCd.add(GetSearchWhCd);}
		if(!"".equals(GetSearchCourseGpCd			)){SearchCourseGpCd.add(GetSearchCourseGpCd);}
		if(!"".equals(GetSearchCourseGpName			)){SearchCourseGpName.add(GetSearchCourseGpName);}
		if(!"".equals(GetSearchCourseCd				)){SearchCourseCd.add(GetSearchCourseCd);}
		if(!"".equals(GetSearchCourseName			)){SearchCourseName.add(GetSearchCourseName);}
		if(!"".equals(GetSearchDeliCd				)){SearchDeliCd.add(GetSearchDeliCd);}
		if(!"".equals(GetSearchDeliName				)){SearchDeliName.add(GetSearchDeliName);}
		
		if(!"".equals(GetSearchCourseOrderMin		)){SearchCourseOrderMin.add(B100_TextControl.TextToInt(GetSearchCourseOrderMin));}
		if(!"".equals(GetSearchCourseOrderMax		)){SearchCourseOrderMax.add(B100_TextControl.TextToInt(GetSearchCourseOrderMax));}
		if(!"".equals(GetSearchDriverWhCd			)){SearchDriverWhCd.add(GetSearchDriverWhCd);}
		if(!"".equals(GetSearchDriverCompanyCd		)){SearchDriverCompanyCd.add(GetSearchDriverCompanyCd);}
		if(!"".equals(GetSearchDriverCompanyName	)){SearchDriverCompanyName.add(GetSearchDriverCompanyName);}
		if(!"".equals(GetSearchDriverCd				)){SearchDriverCd.add(GetSearchDriverCd);}
		if(!"".equals(GetSearchDriverName			)){SearchDriverName.add(GetSearchDriverName);}
		if(!"".equals(GetSearchSetBinNo				)){SearchSetBinNo.add(B100_TextControl.TextToInt(GetSearchSetBinNo));}
		
		if(!"".equals(GetSearchEntryDateStr			)){SearchEntryDateStr.add(GetSearchEntryDateStr);}
		if(!"".equals(GetSearchEntryDateEnd			)){SearchEntryDateEnd.add(GetSearchEntryDateEnd);}
		if(!"".equals(GetSearchUpdateDateStr		)){SearchUpdateDateStr.add(GetSearchUpdateDateStr);}
		if(!"".equals(GetSearchUpdateDateEnd		)){SearchUpdateDateEnd.add(GetSearchUpdateDateEnd);}
		
		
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
}