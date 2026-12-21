import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_CourseDeliveryMst_02_ExcelEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColSetWhCd 			= 0;	//出発倉庫コード
	static final int ColSetCourseGpCd 	= 2;	//コースグループCD
	static final int ColSetCourseCd 		= 4;	//コースCd
	static final int ColSetDeliCd 		= 6;	//届先Cd
	static final int ColSetCourseOrder	=11;	//コース配送順序
	static final int ColSetWHName			= 1;	//出荷倉庫名
	static final int ColSetlCourseGpName	= 3;	//コースグループ名
	static final int ColSetCourseName		= 5;	//コース名
	static final int ColSetDeliName		= 7;	//届先名
	static final int ColSetDeliAdd01		= 8;	//届先住所01
	static final int ColSetDeliAdd02		= 9;	//届先住所02
	static final int ColSetDeliAdd03		=10;	//届先住所03
	
	public static void CourseDeliveryMstExcelEntry(int x,int y,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,600,200,"Corgi00コース配送先マスタ登録（エクセル）　WM100_CourseDeliveryMst_02_ExcelEntry","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース配送先マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		final String[] SheetList = B100_ExcelControl.ExcelSheetList(TgtFilePath);
		
		JLabel LB_SheetList				= B100_FrameParts.JLabelSet(		 20, 45,300,20,"登録するシートを選択してください"		,11,0);
		final JComboBox   TB_SheetList	= B100_FrameParts.JComboBoxSet( 	 20, 70,250,20,SheetList,11);	//シート一覧
		
		main_fm.add(LB_SheetList);
		main_fm.add(TB_SheetList);	//シート一覧
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String SheetName = SheetList[TB_SheetList.getSelectedIndex()];
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				CourseDeliveryMstExcelEntryMain(0,0,TgtFilePath,SheetName);
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
			}
		});
	}
	private static void CourseDeliveryMstExcelEntryMain(int x,int y,String TgtFilePath,String SheetName) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,850,800,"Corgi00コース配送先マスタ登録（エクセル）　WM100_CourseDeliveryMst_02_ExcelEntry","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コース配送先マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtCourseDeliveryMSTRt = M100_CourseDeliveryMSTRt.RtCourseDeliveryMSTRt();
		
		Object[][] NeedCol = {
				 {RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColWhCd][3]			,1,0,ColSetWhCd}			//出発倉庫コード
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpCd][3]	,1,1,ColSetCourseGpCd}	//コースグループCD
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseCd][3]		,1,2,ColSetCourseCd}		//コースCd
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliCd][3]			,1,3,ColSetDeliCd}		//届先Cd
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseOrder][3]	,0,4,ColSetCourseOrder}	//コース配送順序
				};

		Object[][] AddNeedCol = {
				 {RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColWHName][3]			,1,NeedCol.length+0,ColSetWHName}			//出荷倉庫名
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseGpName][3]	,1,NeedCol.length+1,ColSetlCourseGpName}	//コースグループ名
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColCourseName][3]	,1,NeedCol.length+2,ColSetCourseName}		//コース名
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliName][3]		,1,NeedCol.length+3,ColSetDeliName}		//届先名
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd01][3]		,1,NeedCol.length+4,ColSetDeliAdd01}		//届先住所01
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd02][3]		,1,NeedCol.length+5,ColSetDeliAdd02}		//届先住所02
				,{RtCourseDeliveryMSTRt[M100_CourseDeliveryMSTRt.ColDeliAdd03][3]		,1,NeedCol.length+6,ColSetDeliAdd03}		//届先住所03
				};
		
		Object[][] ViewCol = new Object[NeedCol.length+AddNeedCol.length][4];
		for(int i01=0;i01<NeedCol.length;i01++) {
			for(int i02=0;i02<4;i02++) {
				ViewCol[i01][i02]	= NeedCol[i01][i02];
			}
		}
		for(int i01=NeedCol.length;i01<NeedCol.length+AddNeedCol.length;i01++) {
			for(int i02=0;i02<4;i02++) {
				ViewCol[i01][i02]	= AddNeedCol[i01-NeedCol.length][i02];
			}
		}
		
		JLabel LB_SheetList	= B100_FrameParts.JLabelSet(	10, 40,600,20,"以下のデータを登録しようとしています※データ内の重複はチェックしません",11,0);
		main_fm.add(LB_SheetList);
		
		String[] columnNames01 = new String[ViewCol.length+1];
		columnNames01[0] = "Fg";
		for(int i=0;i<ViewCol.length;i++) {columnNames01[(int)ViewCol[i][3]+1] = (String)ViewCol[i][0];}
		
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
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);
		for(int i=0;i<ViewCol.length;i++) {
			if(0==(int)ViewCol[i][1]) {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());	
			}else {
				column = columnModel01.getColumn(i+1);	column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	
			}
		}
		
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,65,800,600,tb01);
		main_fm.add(scpn01);
		
		//ヘッダ行取得⇒フィールド名判定
		//必要フィールドなければシート選択に戻る
		Object[][] HeaderRead = B100_ExcelControl.ExcelRead2(TgtFilePath,SheetName,1,0);
		boolean ErrFg = false;
		
		if(null==HeaderRead||0==HeaderRead.length) {
			ErrFg = true;
		}else {
			for(int i01=0;i01<NeedCol.length;i01++) {
				boolean UnHitFg = true;
				
				for(int i02=0;i02<HeaderRead[0].length;i02++) {
					if(((String)NeedCol[i01][0]).equals(""+HeaderRead[0][i02])) {
						UnHitFg = false;
						NeedCol[i01][2] = i02;
						
						i02=1+HeaderRead[0].length;
					}
				}
				if(UnHitFg) {
					ErrFg = true;
				}
			}
		}
		if(ErrFg) {
			SetX=main_fm.getX();
			SetY=main_fm.getY();

			main_fm.setVisible(false);
			main_fm.dispose();
			
			String Msg = "ヘッダ行で取込ファイルのレイアウト判別ができませんでした。\n確認しやがれください\n";
			for(int i=0;i<NeedCol.length;i++) {
				if(0<i&&0==i%5) {
					Msg = Msg + (String)NeedCol[i][0] + ",\n";
				}else {
					Msg = Msg + (String)NeedCol[i][0] + ",";
				}
			}
			Msg = Msg+"\nがヘッダに必要です";
			
			JOptionPane.showMessageDialog(null, Msg);
			CourseDeliveryMstExcelEntry(0,0,TgtFilePath);
		}else {
			int[] ClmnType = new int[HeaderRead[0].length];
			for(int i=0;i<ClmnType.length;i++) {ClmnType[i]=1;}
			
			for(int i01=0;i01<NeedCol.length;i01++) {
				ClmnType[(int)NeedCol[i01][2]]=(int)NeedCol[i01][1];
			}
			Object[][] ExcelRead = B100_ExcelControl.ExcelRead(TgtFilePath,SheetName,ClmnType,true);
			Object[][] CheckOb = new Object[ExcelRead.length][ViewCol.length];
			
			
					
			if(0<ExcelRead.length&&ClmnType.length<=ExcelRead[0].length) {
				for(int i=0;i<ExcelRead.length;i++) {
					for(int i01=0;i01<NeedCol.length;i01++) {
						CheckOb[i][(int)NeedCol[i01][3]]=ExcelRead[i][(int)NeedCol[i01][2]];
					}
				}
			}
			ArrayList<String> ErrMsg = ErrCheck(CheckOb);
			
			for(int i=0;i<CheckOb.length;i++) {
				Object[] SetOb = new Object[CheckOb[i].length+1];
				SetOb[0]	= false;
				for(int i01=0;i01<CheckOb[i].length;i01++) {
					SetOb[1+i01]	= CheckOb[i][i01];
				}
				MainFmTableModel.addRow(SetOb);
			}
			
			if(null!=ErrMsg && 0<ErrMsg.size()) {
				ErrView(ErrMsg);
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
			}else {
				main_fm.setVisible(true);
			}
			
		}
		RenewFg = true;
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = MainFmTableModel.getRowCount();
					int col_count = MainFmTableModel.getColumnCount();
					Object[][] CheckOb = new Object[row_count][col_count-1];
					for(int i=0;i<row_count;i++){
						for(int i01=1;i01<col_count;i01++) {
							CheckOb[i][i01-1]	= ""+MainFmTableModel.getValueAt(i,i01);
						}
					}
					ArrayList<String> ErrMsg = ErrCheck(CheckOb);
					if(null==ErrMsg||0==ErrMsg.size()) {
						int EntryCount = 0;
						for(int i=0;i<CheckOb.length;i++) {
							String GetWhCd			= B100_TextControl.Trim((String)CheckOb[i][ColSetWhCd]);				//出発倉庫コード
							String GetCourseGpCd	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseGpCd]);		//コースグループCD
							String GetCourseCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseCd]);			//コースCd
							String GetDeliCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliCd]);			//届先Cd
							int GetCourseOrder		= B100_TextControl.TextToInt(B100_TextControl.Trim(""+CheckOb[i][ColSetCourseOrder]));	//コース配送順序
							String GetWHName		= B100_TextControl.Trim((String)CheckOb[i][ColSetWHName]);			//出荷倉庫名
							String GetCourseGpName	= B100_TextControl.Trim((String)CheckOb[i][ColSetlCourseGpName]);	//コースグループ名
							String GetCourseName	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseName]);		//コース名
							String GetDeliName		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliName]);			//届先名
							String GetDeliAdd01		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd01]);		//届先住所01
							String GetDeliAdd02		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd02]);		//届先住所02
							String GetDeliAdd03		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd03]);		//届先住所03
							if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseCd)&&"".equals(GetDeliCd)) {
								
							}else {
								EntryCount=EntryCount+1;
							}
							
						}
						
						String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
						
						String[] SetWhCd		= new String[EntryCount];	//出発倉庫コード
						String[] SetCourseGpCd	= new String[EntryCount];	//コースグループコード
						String[] SetCourseCd	= new String[EntryCount];	//コースCd
						String[] SetDeliCd		= new String[EntryCount];	//届先Cd
						String[] SetEntryDate	= new String[EntryCount];	//登録日
						String[] SetUpdateDate	= new String[EntryCount];	//更新日
						String[] SetEntryUser	= new String[EntryCount];	//登録者
						String[] SetUpdateUser	= new String[EntryCount];	//更新者
						String[] SetCourseOrder	= new String[EntryCount];	//コース配送順序
						
						
						
						EntryCount = 0;
						for(int i=0;i<CheckOb.length;i++) {
							String GetWhCd			= B100_TextControl.Trim((String)CheckOb[i][ColSetWhCd]);				//出発倉庫コード
							String GetCourseGpCd	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseGpCd]);		//コースグループCD
							String GetCourseCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseCd]);			//コースCd
							String GetDeliCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliCd]);			//届先Cd
							int GetCourseOrder		= B100_TextControl.TextToInt(B100_TextControl.Trim(""+CheckOb[i][ColSetCourseOrder]));	//コース配送順序
							String GetWHName		= B100_TextControl.Trim((String)CheckOb[i][ColSetWHName]);			//出荷倉庫名
							String GetCourseGpName	= B100_TextControl.Trim((String)CheckOb[i][ColSetlCourseGpName]);	//コースグループ名
							String GetCourseName	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseName]);		//コース名
							String GetDeliName		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliName]);			//届先名
							String GetDeliAdd01		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd01]);		//届先住所01
							String GetDeliAdd02		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd02]);		//届先住所02
							String GetDeliAdd03		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd03]);		//届先住所03
							if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseCd)&&"".equals(GetDeliCd)) {
								
							}else {
								SetWhCd[EntryCount]			= GetWhCd;			//出発倉庫コード
								SetCourseGpCd[EntryCount]	= GetCourseGpCd;	//コースグループコード
								SetCourseCd[EntryCount]		= GetCourseCd;		//コースCd
								SetDeliCd[EntryCount]		= GetDeliCd;		//届先Cd
								SetEntryDate[EntryCount]	= now_dtm;			//登録日
								SetUpdateDate[EntryCount]	= now_dtm;			//更新日
								SetEntryUser[EntryCount]	= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者
								SetUpdateUser[EntryCount]	= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者
								SetCourseOrder[EntryCount]	= ""+GetCourseOrder;	//コース配送順序
								
								EntryCount=EntryCount+1;
							}
							
						}
						String tgt_table = "KM0124_CourseDeliveryMST";
						String TgtDB = "NYANKO";
						int non_msg_fg = 1;
						Object[][] SetString = {
								 {"WhCd"			,"1"	,"1"	,"Key"	,SetWhCd}			//出発倉庫コード
								,{"CourseGpCd"		,"1"	,"1"	,"Key"	,SetCourseGpCd}		//コースグループコード
								,{"CourseCd"		,"1"	,"1"	,""		,SetCourseCd}		//コースCd
								,{"DeliCd"			,"1"	,"1"	,"Key"	,SetDeliCd}			//届先Cd
								,{"EntryDate"		,"1"	,"0"	,""		,SetEntryDate}		//登録日
								,{"UpdateDate"		,"1"	,"1"	,""		,SetUpdateDate}		//更新日
								,{"EntryUser"		,"1"	,"0"	,""		,SetEntryUser}		//登録者
								,{"UpdateUser"		,"1"	,"1"	,""		,SetUpdateUser}		//更新者
								,{"CourseOrder"		,"1"	,"1"	,""		,SetCourseOrder}	//コース配送順序
								};
						
						A100_InsertUpdateSQL.InsertUpdateSomeRecord(SetString,tgt_table,TgtDB,non_msg_fg);
						
						//ファイルバックアップ
						B100_FolderCheck.FileBackUpNormal(TgtFilePath) ;
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
					}else {
						ErrView(ErrMsg);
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
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseDeliveryMst_00_Search.CourseDeliveryMstSearch(0, 0);
			}
		});
		
	}
	private static ArrayList<String> ErrCheck(Object[][] CheckOb){
		ArrayList<String> ErrMsg = new ArrayList<String>();
		
		ArrayList<String>SearchCourseCd	= new ArrayList<String>();
		ArrayList<String> SearchDECD 			= new ArrayList<String>();
		
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				if(null==CheckOb[i][i01]) {CheckOb[i][i01]	= "";}
			}
			
			String GetWhCd			= B100_TextControl.Trim((String)CheckOb[i][ColSetWhCd]);				//出発倉庫コード
			String GetCourseGpCd	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseGpCd]);		//コースグループCD
			String GetCourseCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseCd]);			//コースCd
			String GetDeliCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliCd]);			//届先Cd
			int GetCourseOrder		= B100_TextControl.TextToInt(B100_TextControl.Trim(""+CheckOb[i][ColSetCourseOrder]));	//コース配送順序
			String GetWHName		= B100_TextControl.Trim((String)CheckOb[i][ColSetWHName]);			//出荷倉庫名
			String GetCourseGpName	= B100_TextControl.Trim((String)CheckOb[i][ColSetlCourseGpName]);	//コースグループ名
			String GetCourseName	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseName]);		//コース名
			String GetDeliName		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliName]);			//届先名
			String GetDeliAdd01		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd01]);		//届先住所01
			String GetDeliAdd02		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd02]);		//届先住所02
			String GetDeliAdd03		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd03]);		//届先住所03
			
			if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseCd)&&"".equals(GetDeliCd)) {
				
			}else {
				boolean UnErrFg = true;
				int RowNo = i+1;
				if("".equals(GetWhCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:出発倉庫コードは必須です");
				}else {
					
				}
				if("".equals(GetCourseGpCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:コースグループコードは必須です");
				}else {
					
				}
				if("".equals(GetCourseCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:コースコードは必須です");
				}else {
					SearchCourseCd.add(GetCourseCd);
				}
				if("".equals(GetDeliCd)) {
					UnErrFg = false;
					ErrMsg.add(RowNo+"行目エラー:届先コードは必須です");
				}else {
					SearchDECD.add(GetDeliCd);
				}
			}
		}
		Object[][] CourseMSTRt		= CourseMSTRt(SearchCourseCd);
		Object[][] DeliveryMstRt	= DeliveryMstRt(SearchDECD);
		
		for(int i=0;i<CheckOb.length;i++) {
			String GetWhCd			= B100_TextControl.Trim((String)CheckOb[i][ColSetWhCd]);				//出発倉庫コード
			String GetCourseGpCd	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseGpCd]);		//コースグループCD
			String GetCourseCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseCd]);			//コースCd
			String GetDeliCd		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliCd]);			//届先Cd
			int GetCourseOrder		= B100_TextControl.TextToInt(B100_TextControl.Trim(""+CheckOb[i][ColSetCourseOrder]));	//コース配送順序
			String GetWHName		= B100_TextControl.Trim((String)CheckOb[i][ColSetWHName]);			//出荷倉庫名
			String GetCourseGpName	= B100_TextControl.Trim((String)CheckOb[i][ColSetlCourseGpName]);	//コースグループ名
			String GetCourseName	= B100_TextControl.Trim((String)CheckOb[i][ColSetCourseName]);		//コース名
			String GetDeliName		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliName]);			//届先名
			String GetDeliAdd01		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd01]);		//届先住所01
			String GetDeliAdd02		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd02]);		//届先住所02
			String GetDeliAdd03		= B100_TextControl.Trim((String)CheckOb[i][ColSetDeliAdd03]);		//届先住所03
			
			int RowNo = i+1;
			if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseCd)&&"".equals(GetDeliCd)) {
				
			}else {
				boolean UnHitFg = true;
				for(int i01=0;i01<CourseMSTRt.length;i01++) {
					String CheckWhCd				= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColWhCd];
					String CheckWHName				= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColWHName];
					String CheckCourseGpCd			= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColCourseGpCd];
					String CheckCourseGpName		= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColCourseGpName];
					String CheckCourseCd			= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColCourseCd];
					String CheckCourseName			= (String)CourseMSTRt[i01][M100_CourseMSTRt.ColCourseName];
					
					if(GetWhCd.equals(CheckWhCd)
							&&GetCourseGpCd.equals(CheckCourseGpCd)
							&&GetCourseCd.equals(CheckCourseCd)
							) {
						CheckOb[i][ColSetWHName]			= CheckWHName;
						CheckOb[i][ColSetlCourseGpName]	= CheckCourseGpName;
						CheckOb[i][ColSetCourseName]		= CheckCourseName;
						UnHitFg = false;
						i01=CourseMSTRt.length+1;
					}
				}
				if(UnHitFg) {
					ErrMsg.add(RowNo+"行目エラー:倉庫CD("+GetWhCd+")コースグループCD("+GetCourseGpCd+")コースコード("+GetCourseCd+")は配送コースマスタに存在しません");
				}
				
				UnHitFg = true;
				for(int i01=0;i01<DeliveryMstRt.length;i01++) {
					String CheckDECD			= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColDECD];			//届先CD
					String CheckDepartmentCd	= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColDepartmentCd];	//部署CD
					String CheckDEName01		= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColDEName01];		//届先表記名
					String CheckDEName02		= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColDEName02];		//届先正式名
					String CheckDEName03		= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColDEName03];		//届先略名
					String CheckPost			= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColPost];			//届先郵便
					String CheckAdd01			= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColAdd01];			//届先住所1
					String CheckAdd02			= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColAdd02];			//届先住所2
					String CheckAdd03			= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColAdd03];			//届先住所3
					String CheckTel				= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColTel];			//届先電話
					String CheckFax				= (String)DeliveryMstRt[i01][M100_DeliveryMstRt.ColFax];			//届先FAX
					
					if(GetDeliCd.equals(CheckDECD)) {
						CheckOb[i][ColSetDeliName]	= CheckDEName01;	//届先名
						CheckOb[i][ColSetDeliAdd01]	= CheckAdd01;		//届先住所01
						CheckOb[i][ColSetDeliAdd02]	= CheckAdd02;		//届先住所02
						CheckOb[i][ColSetDeliAdd03]	= CheckAdd03;		//届先住所03
						
						UnHitFg = false;
						i01=DeliveryMstRt.length+1;
					}
				}
				if(UnHitFg) {
					ErrMsg.add(RowNo+"行目エラー:届先CD("+GetDeliCd+")は届先マスタに存在しません");
				}
			}
		}
		
		return ErrMsg;
	}
	
	
	private static Object[][] CourseMSTRt(ArrayList<String>SearchCourseCd){
		ArrayList<String>SearchWhCd					= new ArrayList<String>();
		ArrayList<String>SearchWHName				= new ArrayList<String>();
		ArrayList<String>SearchCourseGpCd			= new ArrayList<String>();
		ArrayList<String>SearchCourseGpName			= new ArrayList<String>();
		//ArrayList<String>SearchCourseCd				= new ArrayList<String>();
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
	
	private static Object[][] DeliveryMstRt(ArrayList<String> SearchDECD){
		//ArrayList<String> SearchDECD 			= new ArrayList<String>();
		ArrayList<String> SearchDepartmentCd 	= new ArrayList<String>();
		ArrayList<String> SearchDEName 			= new ArrayList<String>();
		ArrayList<String> SearchPost 			= new ArrayList<String>();
		ArrayList<String> SearchAdd 			= new ArrayList<String>();
		ArrayList<String> SearchTel 			= new ArrayList<String>();
		ArrayList<String> SearchFax 			= new ArrayList<String>();
		ArrayList<String> SearchMail 			= new ArrayList<String>();
		ArrayList<String> SearchCom 			= new ArrayList<String>();
		ArrayList<String> SearchPrefecturesCd 	= new ArrayList<String>();
		ArrayList<String> SearchMunicipalityCd 	= new ArrayList<String>();
		ArrayList<String> SearchDelFg 			= new ArrayList<String>();
		boolean SearcNotJis = true;
		boolean SearchTelExactMatch = false;
		boolean AllSearch = false;
		
		Object[][] DeliveryMstRt = M100_DeliveryMstRt.DeliveryMstRt(
			SearchDECD,
			SearchDepartmentCd,
			SearchDEName,
			SearchPost,
			SearchAdd,
			SearchTel,
			SearchFax,
			SearchMail,
			SearchCom,
			SearchPrefecturesCd,
			SearchMunicipalityCd,
			SearchDelFg,
			SearcNotJis,
			SearchTelExactMatch,
			AllSearch
			);
		return DeliveryMstRt;
	}
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\MstControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseDeliveryMst";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseDeliveryMst\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseDeliveryMst\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseDeliveryMst\\Err";
		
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