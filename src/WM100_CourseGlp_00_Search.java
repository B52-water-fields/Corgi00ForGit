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

public class WM100_CourseGlp_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	public static void CourseGlpSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		Object[][] DefinitionRt	= M100_CourseGlpMSTRt.DefinitionRt();
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,860,750,"Corgi00コースグループ検索　WM100_CourseGlp_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コースグループ検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,820,160,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		JLabel LB_SearchWhCd			= B100_FrameParts.JLabelSet(  0, 25,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchWhCd][5]			+":",	11,1);
		JLabel LB_SearchWHName			= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchWHName][5]			+":",	11,1);
		JLabel LB_SearchCourseGpCd		= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchCourseGpCd][5]		+":",	11,1);
		JLabel LB_SearchCourseGpName	= B100_FrameParts.JLabelSet(  0,100,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchCourseGpName][5]	+":",	11,1);
		
		JLabel LB_SearchEntryDate		= B100_FrameParts.JLabelSet(350, 25,100,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchEntryDateStr][5]	+":",	11,1);
		JLabel LB_SearchUpdateDate		= B100_FrameParts.JLabelSet(350, 50,100,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchUpdateDateStr][5]	+":",	11,1);
		
		final JComboBox  TB_SearchWhCd						= B100_FrameParts.JComboBoxSet( 150, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchWHName					= B100_FrameParts.JTextFieldSet(150, 50,100,20,"",11,0);
		final JTextField TB_SearchCourseGpCd				= B100_FrameParts.JTextFieldSet(150, 75,100,20,"",11,0);
		final JTextField TB_SearchCourseGpName				= B100_FrameParts.JTextFieldSet(150,100,100,20,"",11,0);
		
		final JFormattedTextField TB_SearchEntryDateStr		= B100_FrameParts.JFormattedTextFieldSet(450, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchEntryDateEnd		= B100_FrameParts.JFormattedTextFieldSet(620, 25,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateStr	= B100_FrameParts.JFormattedTextFieldSet(450, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
		final JFormattedTextField TB_SearchUpdateDateEnd	= B100_FrameParts.JFormattedTextFieldSet(620, 50,110,20,"",10,0,"YYYY/MM/DD HH:MM:SS");
							 
		JLabel LB2_SearchWHName			= B100_FrameParts.JLabelSet(250, 50, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchCourseGpCd		= B100_FrameParts.JLabelSet(250, 75, 60,20,B100_DefaultVariable.SearchExact			,	11,0);
		JLabel LB2_SearchCourseGpName	= B100_FrameParts.JLabelSet(250,100, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		
		JLabel LB2_SearchEntryDate		= B100_FrameParts.JLabelSet(600, 25,20,20,B100_DefaultVariable.SearchFromTo,10,2);
		JLabel LB2_SearchUpdateDate		= B100_FrameParts.JLabelSet(600, 50,20,20,B100_DefaultVariable.SearchFromTo,10,2);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		//検索・条件クリア
        JButton SearchBtn       = B100_FrameParts.BtnSet(450,100,100,20,"検索",11);
        JButton SearchCrearBtn  = B100_FrameParts.BtnSet(450, 75,100,20,"条件クリア",10);
        
        PN_Search.add(SearchBtn);
        PN_Search.add(SearchCrearBtn);
		
		JButton TB_SearchEntryDateStrAfterBtn   	= B100_FrameParts.BtnSet(560, 25,40,10,"▲",6);
        JButton TB_SearchEntryDateEndAfterBtn   	= B100_FrameParts.BtnSet(730, 25,40,10,"▲",6);
        JButton TB_SearchUpdateDateStrAfterBtn   	= B100_FrameParts.BtnSet(560, 50,40,10,"▲",6);
        JButton TB_SearchUpdateDateEndAfterBtn   	= B100_FrameParts.BtnSet(730, 50,40,10,"▲",6);
        
        JButton TB_SearchEntryDateStrBeforeBtn   	= B100_FrameParts.BtnSet(560, 35,40,10,"▼",6);
        JButton TB_SearchEntryDateEndBeforeBtn   	= B100_FrameParts.BtnSet(730, 35,40,10,"▼",6);
        JButton TB_SearchUpdateDateStrBeforeBtn   	= B100_FrameParts.BtnSet(560, 60,40,10,"▼",6);
        JButton TB_SearchUpdateDateEndBeforeBtn   	= B100_FrameParts.BtnSet(730, 60,40,10,"▼",6);
        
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
        
        PN_Search.add(TB_SearchEntryDateStrAfterBtn);
        PN_Search.add(TB_SearchEntryDateEndAfterBtn);
        PN_Search.add(TB_SearchUpdateDateStrAfterBtn);
        PN_Search.add(TB_SearchUpdateDateEndAfterBtn);
        
        PN_Search.add(TB_SearchEntryDateStrBeforeBtn);
        PN_Search.add(TB_SearchEntryDateEndBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateStrBeforeBtn);
        PN_Search.add(TB_SearchUpdateDateEndBeforeBtn);
		
		PN_Search.add(LB_SearchWhCd);
		PN_Search.add(LB_SearchWHName);
		PN_Search.add(LB_SearchCourseGpCd);
		PN_Search.add(LB_SearchCourseGpName);
		
		PN_Search.add(LB_SearchEntryDate);
		PN_Search.add(LB_SearchUpdateDate);
		
		PN_Search.add(TB_SearchWhCd);
		PN_Search.add(TB_SearchWHName);
		PN_Search.add(TB_SearchCourseGpCd);
		PN_Search.add(TB_SearchCourseGpName);
		
		PN_Search.add(TB_SearchEntryDateStr);
		PN_Search.add(TB_SearchEntryDateEnd);
		PN_Search.add(TB_SearchUpdateDateStr);
		PN_Search.add(TB_SearchUpdateDateEnd);
							 
		PN_Search.add(LB2_SearchWHName);
		PN_Search.add(LB2_SearchCourseGpCd);
		PN_Search.add(LB2_SearchCourseGpName);
		
		PN_Search.add(LB2_SearchEntryDate);
		PN_Search.add(LB2_SearchUpdateDate);
		
		Object[][] RtCourseGlpMSTRt	= M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		String[] columnNames01 = new String[RtCourseGlpMSTRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtCourseGlpMSTRt.length;i++) {
			columnNames01[1+(int)RtCourseGlpMSTRt[i][1]] = ""+RtCourseGlpMSTRt[i][3];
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
		
		for(int i=0;i<RtCourseGlpMSTRt.length;i++) {
			if("int".equals((String)RtCourseGlpMSTRt[i][2])||"float".equals((String)RtCourseGlpMSTRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtCourseGlpMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtCourseGlpMSTRt[i][1]);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,210,820,395,tb01);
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
					
					String GetSearchWhCd			= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchWhCd.getSelectedIndex()]);
					String GetSearchWHName			= B100_TextControl.Trim(TB_SearchWHName.getText());
					String GetSearchCourseGpCd		= B100_TextControl.Trim(TB_SearchCourseGpCd.getText());
					String GetSearchCourseGpName	= B100_TextControl.Trim(TB_SearchCourseGpName.getText());
					
					String GetSearchEntryDateStr	= B100_TextControl.Trim(TB_SearchEntryDateStr.getText());
					String GetSearchEntryDateEnd	= B100_TextControl.Trim(TB_SearchEntryDateEnd.getText());
					String GetSearchUpdateDateStr	= B100_TextControl.Trim(TB_SearchUpdateDateStr.getText());
					String GetSearchUpdateDateEnd	= B100_TextControl.Trim(TB_SearchUpdateDateEnd.getText());
					
					Object[][] CourseGlpMSTRt	= CourseGlpMSTRt(
							GetSearchWhCd,
							GetSearchWHName,
							GetSearchCourseGpCd,
							GetSearchCourseGpName,
							
							GetSearchEntryDateStr,
							GetSearchEntryDateEnd,
							GetSearchUpdateDateStr,
							GetSearchUpdateDateEnd
							);
					for(int i=0;i<CourseGlpMSTRt.length;i++) {
						Object[] SetOb = new Object[CourseGlpMSTRt[i].length+1];
						SetOb[0]	= false;
						for(int i01=0;i01<CourseGlpMSTRt[i].length;i01++) {
							SetOb[i01+1]	= CourseGlpMSTRt[i][i01];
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
		
		//修正ボタン
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					
					String WhCd			= "";
					String CourseGpCd	= "";
					boolean KickFg = false;
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							WhCd			= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseGlpMSTRt.ColWhCd);
							CourseGpCd		= ""+MainFmTableModel.getValueAt(i, 1+M100_CourseGlpMSTRt.ColCourseGpCd);
							KickFg = true;
						}
					}
					
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
	
						main_fm.setVisible(false);
						main_fm.dispose();
						
						WM100_CourseGlp_01_RenewAndCreate.CourseGlpRenewAndCreate(0,0,WhCd,CourseGpCd);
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
					
					WM100_CourseGlp_01_RenewAndCreate.CourseGlpRenewAndCreate(0,0, "", "");
					RenewFg = true;
				}
			}
		});
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","コースグループマスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","コースグループマスタ検索結果",tb01);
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
						WM100_CourseGlp_02_ExcelEntry.CourseGlpExcelEntry(0,0,Selected);
					}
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
	
	private static Object[][] CourseGlpMSTRt(
			String GetSearchWhCd,
			String GetSearchWHName,
			String GetSearchCourseGpCd,
			String GetSearchCourseGpName,
			
			String GetSearchEntryDateStr,
			String GetSearchEntryDateEnd,
			String GetSearchUpdateDateStr,
			String GetSearchUpdateDateEnd
			){
		GetSearchWhCd			= B100_TextControl.Trim(GetSearchWhCd);
		GetSearchWHName			= B100_TextControl.Trim(GetSearchWHName);
		GetSearchCourseGpCd		= B100_TextControl.Trim(GetSearchCourseGpCd);
		GetSearchCourseGpName	= B100_TextControl.Trim(GetSearchCourseGpName);
		
		GetSearchEntryDateStr	= B100_TextControl.Trim(GetSearchEntryDateStr);
		GetSearchEntryDateEnd	= B100_TextControl.Trim(GetSearchEntryDateEnd);
		GetSearchUpdateDateStr	= B100_TextControl.Trim(GetSearchUpdateDateStr);
		GetSearchUpdateDateEnd	= B100_TextControl.Trim(GetSearchUpdateDateEnd);
		
		
		
		ArrayList<String>SearchWhCd				= new ArrayList<String>();
		ArrayList<String>SearchWHName			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
		boolean AllSearch = true;
		
		if(!"".equals(GetSearchWhCd)){SearchWhCd.add(GetSearchWhCd);}
		if(!"".equals(GetSearchWHName)){SearchWHName.add(GetSearchWHName);}
		if(!"".equals(GetSearchCourseGpCd)){SearchCourseGpCd.add(GetSearchCourseGpCd);}
		if(!"".equals(GetSearchCourseGpName)){SearchCourseGpName.add(GetSearchCourseGpName);}
		
		if(!"".equals(GetSearchEntryDateStr)){SearchEntryDateStr.add(GetSearchEntryDateStr);}
		if(!"".equals(GetSearchEntryDateEnd)){SearchEntryDateEnd.add(GetSearchEntryDateEnd);}
		if(!"".equals(GetSearchUpdateDateStr)){SearchUpdateDateStr.add(GetSearchUpdateDateStr);}
		if(!"".equals(GetSearchUpdateDateEnd)){SearchUpdateDateEnd.add(GetSearchUpdateDateEnd);}
		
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
	
	
}