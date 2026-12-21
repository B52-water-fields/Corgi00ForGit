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

public class WM100_Course_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		Object[][] DefinitionRt	= M100_CourseMSTRt.DefinitionRt();
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,750,"Corgi00コース検索　WM100_Course_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		JLabel LB_SearchWhCd				= B100_FrameParts.JLabelSet(	  0, 25,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchWhCd][5]				+":",	11,1);
		JLabel LB_SearchWHName				= B100_FrameParts.JLabelSet(	  0, 50,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchWHName][5]				+":",	11,1);
		JLabel LB_SearchCourseGpCd			= B100_FrameParts.JLabelSet(	  0, 75,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseGpCd][5]			+":",	11,1);
		JLabel LB_SearchCourseGpName		= B100_FrameParts.JLabelSet(	  0,100,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseGpName][5]		+":",	11,1);
		JLabel LB_SearchCourseCd			= B100_FrameParts.JLabelSet(	  0,125,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseCd][5]			+":",	11,1);
		JLabel LB_SearchCourseName			= B100_FrameParts.JLabelSet(	  0,150,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseName][5]			+":",	11,1);
		
		JLabel LB_SearchDriverWhCd			= B100_FrameParts.JLabelSet(	350, 25,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverWhCd][5]			+":",	11,1);
		JLabel LB_SearchDriverWhName		= B100_FrameParts.JLabelSet(	350, 50,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverWhName][5]		+":",	11,1);
		JLabel LB_SearchDriverCompanyCd		= B100_FrameParts.JLabelSet(	350, 75,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverCompanyCd][5]	+":",	11,1);
		JLabel LB_SearchDriverCompanyName	= B100_FrameParts.JLabelSet(	350,100,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverCompanyName][5]	+":",	11,1);
		JLabel LB_SearchDriverCd			= B100_FrameParts.JLabelSet(	350,125,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverCd][5]			+":",	11,1);
		JLabel LB_SearchDriverName			= B100_FrameParts.JLabelSet(	350,150,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchDriverName][5]			+":",	11,1);
		
		JLabel LB_SearchEntryDate			= B100_FrameParts.JLabelSet(	650, 25,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchEntryDateStr][5]		+":",	11,1);
		JLabel LB_SearchUpdateDate			= B100_FrameParts.JLabelSet(	650, 50,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchUpdateDateStr][5]		+":",	11,1);
		JLabel LB_SearchSetBinNo			= B100_FrameParts.JLabelSet(	650, 75,100,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchSetBinNo][5]			+":",	11,1);
		
		final JComboBox  TB_SearchWhCd				= B100_FrameParts.JComboBoxSet( 	150, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchWHName			= B100_FrameParts.JTextFieldSet(	150, 50,100,20,"",11,0);
		final JTextField TB_SearchCourseGpCd		= B100_FrameParts.JTextFieldSet(	150, 75,100,20,"",11,0);
		final JTextField TB_SearchCourseGpName		= B100_FrameParts.JTextFieldSet(	150,100,100,20,"",11,0);
		final JTextField TB_SearchCourseCd			= B100_FrameParts.JTextFieldSet(	150,125,100,20,"",11,0);
		final JTextField TB_SearchCourseName		= B100_FrameParts.JTextFieldSet(	150,150,100,20,"",11,0);
		
		final JComboBox  TB_SearchDriverWhCd		= B100_FrameParts.JComboBoxSet( 	450, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchDriverWhName		= B100_FrameParts.JTextFieldSet(	450, 50,100,20,"",11,0);
		final JTextField TB_SearchDriverCompanyCd	= B100_FrameParts.JTextFieldSet(	450, 75,100,20,"",11,0);
		final JTextField TB_SearchDriverCompanyName	= B100_FrameParts.JTextFieldSet(	450,100,100,20,"",11,0);
		final JTextField TB_SearchDriverCd			= B100_FrameParts.JTextFieldSet(	450,125,100,20,"",11,0);
		final JTextField TB_SearchDriverName		= B100_FrameParts.JTextFieldSet(	450,150,100,20,"",11,0);
		
		final JFormattedTextField TB_SearchEntryDateStr		= B100_FrameParts.JFormattedTextFieldSet(750, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchEntryDateEnd		= B100_FrameParts.JFormattedTextFieldSet(920, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateStr	= B100_FrameParts.JFormattedTextFieldSet(750, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateEnd	= B100_FrameParts.JFormattedTextFieldSet(920, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchSetBinNo			= B100_FrameParts.JFormattedTextFieldSet(750, 75,100,20,"",10,2,"####");
							 
		JLabel LB2_SearchWHName			= B100_FrameParts.JLabelSet(		250, 50, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchCourseGpCd		= B100_FrameParts.JLabelSet(		250, 75, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchCourseGpName	= B100_FrameParts.JLabelSet(		250,100, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchCourseCd		= B100_FrameParts.JLabelSet(		250,125, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchCourseName		= B100_FrameParts.JLabelSet(		250,150, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		
		JLabel LB2_SearchDriverWhName		= B100_FrameParts.JLabelSet(	550, 50, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchDriverCompanyCd	= B100_FrameParts.JLabelSet(	550, 75, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchDriverCompanyName	= B100_FrameParts.JLabelSet(	550,100, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchDriverCd			= B100_FrameParts.JLabelSet(	550,125, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchDriverName			= B100_FrameParts.JLabelSet(	550,150, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		
		JLabel LB2_SearchEntryDate		= B100_FrameParts.JLabelSet(		900, 25,20,20,B100_DefaultVariable.SearchFromTo ,10,2);
		JLabel LB2_SearchUpdateDate		= B100_FrameParts.JLabelSet(	    900, 50,20,20,B100_DefaultVariable.SearchFromTo ,10,2);
		JLabel LB2_SearchSetBinNo		= B100_FrameParts.JLabelSet(		850, 75,60,20,B100_DefaultVariable.SearchExact  ,11,0);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		//検索・条件クリア
        JButton SearchBtn       = B100_FrameParts.BtnSet(750,150,100,20,"検索",11);
        JButton SearchCrearBtn  = B100_FrameParts.BtnSet(750,100,100,20,"条件クリア",10);
        
        PN_Search.add(SearchBtn);
        PN_Search.add(SearchCrearBtn);
		
		JButton TB_SearchEntryDateStrAfterBtn   	= B100_FrameParts.BtnSet( 860, 25,40,10,"▲",6);
        JButton TB_SearchEntryDateEndAfterBtn   	= B100_FrameParts.BtnSet(1030, 25,40,10,"▲",6);
        JButton TB_SearchUpdateDateStrAfterBtn   	= B100_FrameParts.BtnSet( 860, 50,40,10,"▲",6);
        JButton TB_SearchUpdateDateEndAfterBtn   	= B100_FrameParts.BtnSet(1030, 50,40,10,"▲",6);
        
        JButton TB_SearchEntryDateStrBeforeBtn   	= B100_FrameParts.BtnSet( 860, 35,40,10,"▼",6);
        JButton TB_SearchEntryDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1030, 35,40,10,"▼",6);
        JButton TB_SearchUpdateDateStrBeforeBtn   	= B100_FrameParts.BtnSet( 860, 60,40,10,"▼",6);
        JButton TB_SearchUpdateDateEndBeforeBtn   	= B100_FrameParts.BtnSet(1030, 60,40,10,"▼",6);
        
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
		PN_Search.add(LB_SearchWHName);
		PN_Search.add(LB_SearchCourseGpCd);
		PN_Search.add(LB_SearchCourseGpName);
		PN_Search.add(LB_SearchCourseCd);
		PN_Search.add(LB_SearchCourseName);
		
		PN_Search.add(LB_SearchDriverWhCd);
		PN_Search.add(LB_SearchDriverWhName);
		PN_Search.add(LB_SearchDriverCompanyCd);
		PN_Search.add(LB_SearchDriverCompanyName);
		PN_Search.add(LB_SearchDriverCd);
		PN_Search.add(LB_SearchDriverName);
		
		PN_Search.add(LB_SearchEntryDate);
		PN_Search.add(LB_SearchUpdateDate);
		PN_Search.add(LB_SearchSetBinNo);
		
		PN_Search.add(TB_SearchWhCd);
		PN_Search.add(TB_SearchWHName);
		PN_Search.add(TB_SearchCourseGpCd);
		PN_Search.add(TB_SearchCourseGpName);
		PN_Search.add(TB_SearchCourseCd);
		PN_Search.add(TB_SearchCourseName);
		
		PN_Search.add(TB_SearchDriverWhCd);
		PN_Search.add(TB_SearchDriverWhName);
		PN_Search.add(TB_SearchDriverCompanyCd);
		PN_Search.add(TB_SearchDriverCompanyName);
		PN_Search.add(TB_SearchDriverCd);
		PN_Search.add(TB_SearchDriverName);
		
		PN_Search.add(TB_SearchEntryDateStr);
		PN_Search.add(TB_SearchEntryDateEnd);
		PN_Search.add(TB_SearchUpdateDateStr);
		PN_Search.add(TB_SearchUpdateDateEnd);
		PN_Search.add(TB_SearchSetBinNo);
							 
		PN_Search.add(LB2_SearchWHName);
		PN_Search.add(LB2_SearchCourseGpCd);
		PN_Search.add(LB2_SearchCourseGpName);
		PN_Search.add(LB2_SearchCourseCd);
		PN_Search.add(LB2_SearchCourseName);
		
		PN_Search.add(LB2_SearchDriverWhName);
		PN_Search.add(LB2_SearchDriverCompanyCd);
		PN_Search.add(LB2_SearchDriverCompanyName);
		PN_Search.add(LB2_SearchDriverCd);
		PN_Search.add(LB2_SearchDriverName);
		
		PN_Search.add(LB2_SearchEntryDate);
		PN_Search.add(LB2_SearchUpdateDate);
		PN_Search.add(LB2_SearchSetBinNo);
		
		Object[][] RtCourseMSTRt	= M100_CourseMSTRt.RtCourseMSTRt();
		
		String[] columnNames01 = new String[RtCourseMSTRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtCourseMSTRt.length;i++) {
			columnNames01[1+(int)RtCourseMSTRt[i][1]] = ""+RtCourseMSTRt[i][3];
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
		
		for(int i=0;i<RtCourseMSTRt.length;i++) {
			if("int".equals((String)RtCourseMSTRt[i][2])||"float".equals((String)RtCourseMSTRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtCourseMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtCourseMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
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
					String GetSearchWHName				= B100_TextControl.Trim(TB_SearchWHName.getText());
					String GetSearchCourseGpCd			= B100_TextControl.Trim(TB_SearchCourseGpCd.getText());
					String GetSearchCourseGpName		= B100_TextControl.Trim(TB_SearchCourseGpName.getText());
					String GetSearchCourseCd			= B100_TextControl.Trim(TB_SearchCourseCd.getText());
					String GetSearchCourseName			= B100_TextControl.Trim(TB_SearchCourseName.getText());
					
					String GetSearchDriverWhCd			= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchDriverWhCd.getSelectedIndex()]);
					String GetSearchDriverWhName		= B100_TextControl.Trim(TB_SearchDriverWhName.getText());
					String GetSearchDriverCompanyCd		= B100_TextControl.Trim(TB_SearchDriverCompanyCd.getText());
					String GetSearchDriverCompanyName	= B100_TextControl.Trim(TB_SearchDriverCompanyName.getText());
					String GetSearchDriverCd			= B100_TextControl.Trim(TB_SearchDriverCd.getText());
					String GetSearchDriverName			= B100_TextControl.Trim(TB_SearchDriverName.getText());
					
					String GetSearchEntryDateStr		= B100_TextControl.Trim(TB_SearchEntryDateStr.getText());
					String GetSearchEntryDateEnd		= B100_TextControl.Trim(TB_SearchEntryDateEnd.getText());
					String GetSearchUpdateDateStr		= B100_TextControl.Trim(TB_SearchUpdateDateStr.getText());
					String GetSearchUpdateDateEnd		= B100_TextControl.Trim(TB_SearchUpdateDateEnd.getText());
					String GetSearchSetBinNo			= B100_TextControl.Trim(TB_SearchSetBinNo.getText());
					
					Object[][] CourseMSTRt	= CourseMSTRt(
							GetSearchWhCd,
							GetSearchWHName,
							GetSearchCourseGpCd,
							GetSearchCourseGpName,
							GetSearchCourseCd,
							GetSearchCourseName,
							
							GetSearchDriverWhCd,
							GetSearchDriverWhName,
							GetSearchDriverCompanyCd,
							GetSearchDriverCompanyName,
							GetSearchDriverCd,
							GetSearchDriverName,
							
							GetSearchEntryDateStr,
							GetSearchEntryDateEnd,
							GetSearchUpdateDateStr,
							GetSearchUpdateDateEnd,
							GetSearchSetBinNo
							);
					for(int i=0;i<CourseMSTRt.length;i++) {
						Object[] SetOb = new Object[CourseMSTRt[i].length+1];
						SetOb[0]	= false;
						for(int i01=0;i01<CourseMSTRt[i].length;i01++) {
							SetOb[i01+1]	= CourseMSTRt[i][i01];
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
					TB_SearchWHName.setText("");
					TB_SearchCourseGpCd.setText("");
					TB_SearchCourseGpName.setText("");
					TB_SearchCourseCd.setText("");
					TB_SearchCourseName.setText("");
					
					TB_SearchDriverWhCd.setSelectedIndex(0);
					TB_SearchDriverWhName.setText("");
					TB_SearchDriverCompanyCd.setText("");
					TB_SearchDriverCompanyName.setText("");
					TB_SearchDriverCd.setText("");
					TB_SearchDriverName.setText("");
					
					TB_SearchEntryDateStr.setText("");
					TB_SearchEntryDateEnd.setText("");
					TB_SearchUpdateDateStr.setText("");
					TB_SearchUpdateDateEnd.setText("");
					TB_SearchSetBinNo.setText("");
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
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
					int row_count = tb01.getRowCount();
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
					B100_TableControl.TableOutPutCsv("出力先選択","コースマスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","コースマスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン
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
						WM100_Course_02ExcelEntry.CourseExcelEntry(0,0,Selected);
					}
					RenewFg = true;
				}
			}
		});
		
		//修正ボタン
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					
					String WhCd			= "";
					String CourseGpCd	= "";
					String CourseCd		= "";
					
					boolean KickFg = false;
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							WhCd			= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseMSTRt.ColWhCd);
							CourseGpCd		= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseMSTRt.ColCourseGpCd);
							CourseCd		= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseMSTRt.ColCourseCd);
							KickFg = true;
						}
					}
					
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
	
						main_fm.setVisible(false);
						main_fm.dispose();
						
						WM100_Course_01_RenewAndCreate.CourseRenewAndCreate(0,0,WhCd,CourseGpCd,CourseCd);
					}
					
					RenewFg = true;
				}
			}
		});
				
		//新規登録ボタン
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					
					WM100_Course_01_RenewAndCreate.CourseRenewAndCreate(0,0,"","","");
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
	
	private static Object[][] CourseMSTRt(
			String GetSearchWhCd,
			String GetSearchWHName,
			String GetSearchCourseGpCd,
			String GetSearchCourseGpName,
			String GetSearchCourseCd,
			String GetSearchCourseName,
			
			String GetSearchDriverWhCd,
			String GetSearchDriverWhName,
			String GetSearchDriverCompanyCd,
			String GetSearchDriverCompanyName,
			String GetSearchDriverCd,
			String GetSearchDriverName,
			
			String GetSearchEntryDateStr,
			String GetSearchEntryDateEnd,
			String GetSearchUpdateDateStr,
			String GetSearchUpdateDateEnd,
			String GetSearchSetBinNo
			){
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
		boolean AllSearch	= true;
		
		GetSearchWhCd				= B100_TextControl.Trim(GetSearchWhCd);
		GetSearchWHName				= B100_TextControl.Trim(GetSearchWHName);
		GetSearchCourseGpCd			= B100_TextControl.Trim(GetSearchCourseGpCd);
		GetSearchCourseGpName		= B100_TextControl.Trim(GetSearchCourseGpName);
		GetSearchCourseCd			= B100_TextControl.Trim(GetSearchCourseCd);
		GetSearchCourseName			= B100_TextControl.Trim(GetSearchCourseName);
		
		GetSearchDriverWhCd			= B100_TextControl.Trim(GetSearchDriverWhCd);
		GetSearchDriverWhName		= B100_TextControl.Trim(GetSearchDriverWhName);
		GetSearchDriverCompanyCd	= B100_TextControl.Trim(GetSearchDriverCompanyCd);
		GetSearchDriverCompanyName	= B100_TextControl.Trim(GetSearchDriverCompanyName);
		GetSearchDriverCd			= B100_TextControl.Trim(GetSearchDriverCd);
		GetSearchDriverName			= B100_TextControl.Trim(GetSearchDriverName);
		
		GetSearchEntryDateStr		= B100_TextControl.Trim(GetSearchEntryDateStr);
		GetSearchEntryDateEnd		= B100_TextControl.Trim(GetSearchEntryDateEnd);
		GetSearchUpdateDateStr		= B100_TextControl.Trim(GetSearchUpdateDateStr);
		GetSearchUpdateDateEnd		= B100_TextControl.Trim(GetSearchUpdateDateEnd);
		GetSearchSetBinNo			= B100_TextControl.Trim(GetSearchSetBinNo);
		
		if(!"".equals(GetSearchWhCd				)){SearchWhCd.add(GetSearchWhCd);}
		if(!"".equals(GetSearchWHName			)){SearchWHName.add(GetSearchWHName);}
		if(!"".equals(GetSearchCourseGpCd		)){SearchCourseGpCd.add(GetSearchCourseGpCd);}
		if(!"".equals(GetSearchCourseGpName		)){SearchCourseGpName.add(GetSearchCourseGpName);}
		if(!"".equals(GetSearchCourseCd			)){SearchCourseCd.add(GetSearchCourseCd);}
		if(!"".equals(GetSearchCourseName		)){SearchCourseName.add(GetSearchCourseName);}
		
		if(!"".equals(GetSearchDriverWhCd		)){SearchDriverWhCd.add(GetSearchDriverWhCd);}
		if(!"".equals(GetSearchDriverWhName		)){SearchDriverWhName.add(GetSearchDriverWhName);}
		if(!"".equals(GetSearchDriverCompanyCd	)){SearchDriverCompanyCd.add(GetSearchDriverCompanyCd);}
		if(!"".equals(GetSearchDriverCompanyName)){SearchDriverCompanyName.add(GetSearchDriverCompanyName);}
		if(!"".equals(GetSearchDriverCd			)){SearchDriverCd.add(GetSearchDriverCd);}
		if(!"".equals(GetSearchDriverName		)){SearchDriverName.add(GetSearchDriverName);}
		
		if(!"".equals(GetSearchEntryDateStr		)){SearchEntryDateStr.add(GetSearchEntryDateStr);}
		if(!"".equals(GetSearchEntryDateEnd		)){SearchEntryDateEnd.add(GetSearchEntryDateEnd);}
		if(!"".equals(GetSearchUpdateDateStr	)){SearchUpdateDateStr.add(GetSearchUpdateDateStr);}
		if(!"".equals(GetSearchUpdateDateEnd	)){SearchUpdateDateEnd.add(GetSearchUpdateDateEnd);}
		if(!"".equals(GetSearchSetBinNo			)){SearchSetBinNo.add(B100_TextControl.TextToInt(GetSearchSetBinNo));}
		
		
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
	
	
	
}