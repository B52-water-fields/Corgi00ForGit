import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT200_CourseMstSearchSubFm{
	//検索子画面としてコースマスタ検索する
	//業務系の画面から召喚される
	static boolean RenewFg;
	
	static final int RtJFrame				= 0;
	static final int RtDefaultTableModel	= 1;
	static final int RtJTable				= 2;
	static final int EntryBtn				= 3;
	
	public static Object[] CourseMstSearchSubFm(int x,int y,String WhCd,String CourseGpCd,String BackGroundColor) {
		RenewFg=false;
		
		final JFrame Course_fm 	= B100_FrameParts.FrameCreate(x+10,y+10,800,750,"Corgi00コースグループ検索　WT200_CourseGpMstSearchSubFm",BackGroundColor);
		JLabel 	CourseUserinfo 	= B100_FrameParts.UserInfo();
		JButton CourseExit_btn 	= B100_FrameParts.ExitBtn();
		JButton CourseEntry_btn 	= B100_FrameParts.EntryBtn();
		
		Course_fm.add(CourseUserinfo);
		Course_fm.add(CourseExit_btn);
		
		JButton CourseSnapshotBtn = B100_FrameParts.SnapshotBtn();
		Course_fm.add(CourseSnapshotBtn);
		//スナップショットボタン押下時の挙動
		CourseSnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(CourseSnapshotBtn,"Corgi00コースグループ検索.png");
			}
		});
		Course_fm.add(CourseEntry_btn);
		Object[][] DefinitionRt	= M100_CourseMSTRt.DefinitionRt();
		
		JLabel LB_SearchWhCd				= B100_FrameParts.JLabelSet(	  0, 25,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchWhCd][5]				+":",	11,1);
		JLabel LB_SearchCourseGpCd			= B100_FrameParts.JLabelSet(	  0, 50,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseGpCd][5]			+":",	11,1);
		JLabel LB_SearchCourseGpName		= B100_FrameParts.JLabelSet(	  0, 75,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseGpName][5]		+":",	11,1);
		JLabel LB_SearchCourseCd			= B100_FrameParts.JLabelSet(	  0,100,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseCd][5]			+":",	11,1);
		JLabel LB_SearchCourseName			= B100_FrameParts.JLabelSet(	  0,125,150,20,(String)DefinitionRt[M100_CourseMSTRt.ColSearchCourseName][5]			+":",	11,1);
		
		final JComboBox  TB_SearchWhCd				= B100_FrameParts.JComboBoxSet( 	150, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchCourseGpCd		= B100_FrameParts.JTextFieldSet(	150, 50,100,20,"",11,0);
		final JTextField TB_SearchCourseGpName		= B100_FrameParts.JTextFieldSet(	150, 75,100,20,"",11,0);
		final JTextField TB_SearchCourseCd			= B100_FrameParts.JTextFieldSet(	150,100,100,20,"",11,0);
		final JTextField TB_SearchCourseName		= B100_FrameParts.JTextFieldSet(	150,125,100,20,"",11,0);
		
		JLabel LB2_SearchCourseGpCd		= B100_FrameParts.JLabelSet(		250, 50, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchCourseGpName	= B100_FrameParts.JLabelSet(		250, 75, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		JLabel LB2_SearchCourseCd		= B100_FrameParts.JLabelSet(		250,100, 60,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchCourseName		= B100_FrameParts.JLabelSet(		250,125, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		if(null!=WhCd && !"".equals(WhCd)) {
			TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],WhCd,true));
			TB_SearchWhCd.setEnabled(false);
		}
		if(null!=CourseGpCd && !"".equals(CourseGpCd)) {
			TB_SearchCourseGpCd.setText(CourseGpCd);
			TB_SearchCourseGpCd.setEnabled(false);
			TB_SearchCourseGpName.setEnabled(false);
		}
		JButton CourseSearchKickBtn			= B100_FrameParts.BtnSet(		 320,125,100,20,"検索",11);
		
		Course_fm.add(LB_SearchWhCd);
		Course_fm.add(LB_SearchCourseGpCd);
		Course_fm.add(LB_SearchCourseGpName);
		Course_fm.add(LB_SearchCourseCd);
		Course_fm.add(LB_SearchCourseName);
		
		Course_fm.add(TB_SearchWhCd);
		Course_fm.add(TB_SearchCourseGpCd);
		Course_fm.add(TB_SearchCourseGpName);
		Course_fm.add(TB_SearchCourseCd);
		Course_fm.add(TB_SearchCourseName);
		
		Course_fm.add(LB2_SearchCourseGpCd);
		Course_fm.add(LB2_SearchCourseGpName);
		Course_fm.add(LB2_SearchCourseCd);
		Course_fm.add(LB2_SearchCourseName);
		
		Course_fm.add(CourseSearchKickBtn);
		
		Object[][] RtCourseMSTRt = M100_CourseMSTRt.RtCourseMSTRt();
		
		String[] columnNamesCourse = new String[RtCourseMSTRt.length+1];
		
		columnNamesCourse[0] = "Fg";
		for(int i=0;i<RtCourseMSTRt.length;i++) {
			columnNamesCourse[1+(int)RtCourseMSTRt[i][1]] = ""+RtCourseMSTRt[i][3];
		}
		
		//編集可能カラム1列目のみ
		final DefaultTableModel tableModel_msCourse = new B100_TableControl.MyTableModel00(columnNamesCourse,0);
		
		final JTable tbCourse = new JTable(tableModel_msCourse);
		tbCourse.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbCourse.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbCourse.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelCourse
		= (DefaultTableColumnModel)tbCourse.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModelCourse.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtCourseMSTRt.length;i++) {
			if("int".equals((String)RtCourseMSTRt[i][2])||"float".equals((String)RtCourseMSTRt[i][2])) {
				column = columnModelCourse.getColumn(1+(int)RtCourseMSTRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModelCourse.getColumn(1+(int)RtCourseMSTRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpnCourse = B100_FrameParts.JScrollPaneSet(10,225,760,380,tbCourse);
		Course_fm.add(scpnCourse);
		
		RenewFg=true;
		
		CourseSearchKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tbCourse.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						tableModel_msCourse.removeRow(0);
					}
					
					String GetSearchWhCd			= B100_DefaultVariable.SearchWhList[1][TB_SearchWhCd.getSelectedIndex()];
					String GetSearchCourseGpCd		= TB_SearchCourseGpCd.getText();
					String GetSearchCourseGpName	= TB_SearchCourseGpName.getText();
					String GetSearchCourseCd		= TB_SearchCourseCd.getText();
					String GetSearchCourseName		= TB_SearchCourseName.getText();
					
					Object[][] CourseMSTRt	= CourseMSTRt(
							GetSearchWhCd,
							GetSearchCourseGpCd,
							GetSearchCourseGpName,
							GetSearchCourseCd,
							GetSearchCourseName
							);
					
					for(int i=0;i<CourseMSTRt.length;i++) {
						Object[] SetOb = new Object[1+CourseMSTRt[i].length];
						SetOb[0]	= false;
						for(int i01=0;i01<CourseMSTRt[i].length;i01++) {
							SetOb[1+i01]	= CourseMSTRt[i][i01];
						}
						tableModel_msCourse.addRow(SetOb);
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_msCourse.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tbCourse.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_msCourse.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		
		CourseExit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				Course_fm.setVisible(false);
			}
		});
		
		Object[] Rt = {
				Course_fm
				,tableModel_msCourse
				,tbCourse
				,CourseEntry_btn
				};
		return Rt;
		
	}
	
	private static Object[][] CourseMSTRt(
			String GetSearchWhCd,
			String GetSearchCourseGpCd,
			String GetSearchCourseGpName,
			String GetSearchCourseCd,
			String GetSearchCourseName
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
		
		GetSearchWhCd			= B100_TextControl.Trim(GetSearchWhCd);
		GetSearchCourseGpCd		= B100_TextControl.Trim(GetSearchCourseGpCd);
		GetSearchCourseGpName	= B100_TextControl.Trim(GetSearchCourseGpName);
		GetSearchCourseCd		= B100_TextControl.Trim(GetSearchCourseCd);
		GetSearchCourseName		= B100_TextControl.Trim(GetSearchCourseName);
		
		if(!"".equals(GetSearchWhCd			)){SearchWhCd.add(GetSearchWhCd);}
		if(!"".equals(GetSearchCourseGpCd	)){SearchCourseGpCd.add(GetSearchCourseGpCd);}
		if(!"".equals(GetSearchCourseGpName	)){SearchCourseGpName.add(GetSearchCourseGpName);}
		if(!"".equals(GetSearchCourseCd		)){SearchCourseCd.add(GetSearchCourseCd);}
		if(!"".equals(GetSearchCourseName	)){SearchCourseName.add(GetSearchCourseName);}
		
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