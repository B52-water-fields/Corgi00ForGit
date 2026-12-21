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

public class WT200_CourseGpMstSearchSubFm{
	//検索子画面としてコースグループマスタ検索する
	//業務系の画面から召喚される
	static boolean RenewFg;
	
	static final int RtJFrame				= 0;
	static final int RtDefaultTableModel	= 1;
	static final int RtJTable				= 2;
	static final int EntryBtn				= 3;
	public static Object[] CourseGpMstSearchSubFm(int x,int y,String BackGroundColor) {
		RenewFg=false;
		
		final JFrame CourseGp_fm 	= B100_FrameParts.FrameCreate(x+10,y+10,800,750,"Corgi00コースグループ検索　WT200_CourseGpMstSearchSubFm",BackGroundColor);
		JLabel 	CourseGpUserinfo 	= B100_FrameParts.UserInfo();
		JButton CourseGpExit_btn 	= B100_FrameParts.ExitBtn();
		JButton CourseGpEntry_btn 	= B100_FrameParts.EntryBtn();
		
		CourseGp_fm.add(CourseGpUserinfo);
		CourseGp_fm.add(CourseGpExit_btn);
		
		JButton CourseGpSnapshotBtn = B100_FrameParts.SnapshotBtn();
		CourseGp_fm.add(CourseGpSnapshotBtn);
		//スナップショットボタン押下時の挙動
		CourseGpSnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(CourseGpSnapshotBtn,"Corgi00コースグループ検索.png");
			}
		});
		CourseGp_fm.add(CourseGpEntry_btn);
		Object[][] DefinitionRt	= M100_CourseGlpMSTRt.DefinitionRt();
		
		JLabel LB_SearchWhCd			= B100_FrameParts.JLabelSet(  0, 25,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchWhCd][5]			+":",	11,1);
		JLabel LB_SearchCourseGpCd		= B100_FrameParts.JLabelSet(  0, 50,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchCourseGpCd][5]		+":",	11,1);
		JLabel LB_SearchCourseGpName	= B100_FrameParts.JLabelSet(  0, 75,150,20,(String)DefinitionRt[M100_CourseGlpMSTRt.ColSearchCourseGpName][5]	+":",	11,1);
		
		final JComboBox  TB_SearchWhCd						= B100_FrameParts.JComboBoxSet( 150, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);
		final JTextField TB_SearchCourseGpCd				= B100_FrameParts.JTextFieldSet(150, 50,100,20,"",11,0);
		final JTextField TB_SearchCourseGpName				= B100_FrameParts.JTextFieldSet(150, 75,100,20,"",11,0);
							 
		JLabel LB2_SearchCourseGpCd		= B100_FrameParts.JLabelSet(250, 50, 60,20,B100_DefaultVariable.SearchExact			,	11,0);
		JLabel LB2_SearchCourseGpName	= B100_FrameParts.JLabelSet(250, 75, 60,20,B100_DefaultVariable.SearchPartial		,	11,0);
		
		TB_SearchWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
		
		JButton CourseGpSearchKickBtn			= B100_FrameParts.BtnSet(	 150,100,100,20,"検索",11);
		
		CourseGp_fm.add(LB_SearchWhCd);
		CourseGp_fm.add(LB_SearchCourseGpCd);
		CourseGp_fm.add(LB_SearchCourseGpName);
		
		CourseGp_fm.add(TB_SearchWhCd);
		CourseGp_fm.add(TB_SearchCourseGpCd);
		CourseGp_fm.add(TB_SearchCourseGpName);
							 
		CourseGp_fm.add(LB2_SearchCourseGpCd);
		CourseGp_fm.add(LB2_SearchCourseGpName);
		
		CourseGp_fm.add(CourseGpSearchKickBtn);
		
		Object[][] RtCourseGlpMSTRt = M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		String[] columnNamesCourseGp = new String[RtCourseGlpMSTRt.length+1];
		
		columnNamesCourseGp[0] = "Fg";
		for(int i=0;i<RtCourseGlpMSTRt.length;i++) {
			columnNamesCourseGp[1+(int)RtCourseGlpMSTRt[i][1]] = ""+RtCourseGlpMSTRt[i][3];
		}
		
		//編集可能カラム1列目のみ
		final DefaultTableModel tableModel_msCourseGp = new B100_TableControl.MyTableModel00(columnNamesCourseGp,0);
		
		final JTable tbCourseGp = new JTable(tableModel_msCourseGp);
		tbCourseGp.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tbCourseGp.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tbCourseGp.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelCourseGp
		= (DefaultTableColumnModel)tbCourseGp.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModelCourseGp.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtCourseGlpMSTRt.length;i++) {
			if("int".equals((String)RtCourseGlpMSTRt[i][2])||"float".equals((String)RtCourseGlpMSTRt[i][2])) {
				column = columnModelCourseGp.getColumn(1+(int)RtCourseGlpMSTRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModelCourseGp.getColumn(1+(int)RtCourseGlpMSTRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpnCourseGp = B100_FrameParts.JScrollPaneSet(10,225,760,380,tbCourseGp);
		CourseGp_fm.add(scpnCourseGp);
		
		RenewFg=true;
		
		CourseGpSearchKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tbCourseGp.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						tableModel_msCourseGp.removeRow(0);
					}
					
					String GetSearchWhCd			= B100_DefaultVariable.SearchWhList[1][TB_SearchWhCd.getSelectedIndex()];
					String GetSearchCourseGpCd		= TB_SearchCourseGpCd.getText();
					String GetSearchCourseGpName	= TB_SearchCourseGpName.getText();
					
					Object[][] CourseGlpMSTRt	= CourseGlpMSTRt(
														GetSearchWhCd,
														GetSearchCourseGpCd,
														GetSearchCourseGpName
														);
					for(int i=0;i<CourseGlpMSTRt.length;i++) {
						Object[] SetOb = new Object[1+CourseGlpMSTRt[i].length];
						SetOb[0]	= false;
						for(int i01=0;i01<CourseGlpMSTRt[i].length;i01++) {
							SetOb[1+i01]	= CourseGlpMSTRt[i][i01];
						}
						tableModel_msCourseGp.addRow(SetOb);
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_msCourseGp.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tbCourseGp.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_msCourseGp.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		CourseGpExit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				CourseGp_fm.setVisible(false);
			}
		});
		Object[] Rt = {
				CourseGp_fm
				,tableModel_msCourseGp
				,tbCourseGp
				,CourseGpEntry_btn
				};
		return Rt;
	}
	
	private static Object[][] CourseGlpMSTRt(
			String GetSearchWhCd,
			String GetSearchCourseGpCd,
			String GetSearchCourseGpName
			){
		ArrayList<String>SearchWhCd				= new ArrayList<String>();
		ArrayList<String>SearchWHName			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd		= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateStr		= new ArrayList<String>();
		ArrayList<String>SearchEntryDateEnd		= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateStr	= new ArrayList<String>();
		ArrayList<String>SearchUpdateDateEnd	= new ArrayList<String>();
		boolean AllSearch = true;
		
		GetSearchWhCd			= B100_TextControl.Trim(GetSearchWhCd);
		GetSearchCourseGpCd		= B100_TextControl.Trim(GetSearchCourseGpCd);
		GetSearchCourseGpName	= B100_TextControl.Trim(GetSearchCourseGpName);
		
		if(!"".equals(GetSearchWhCd			)) {SearchWhCd.add(GetSearchWhCd);}
		if(!"".equals(GetSearchCourseGpCd	)) {SearchCourseGpCd.add(GetSearchCourseGpCd);}
		if(!"".equals(GetSearchCourseGpName	)) {SearchCourseGpName.add(GetSearchCourseGpName);}
		
		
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