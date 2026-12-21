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

public class WM100_CourseGlp_02_ExcelEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CourseGlpExcelEntry(int x,int y,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,600,200,"Corgi00コースグループマスタ登録（エクセル）　WM100_CourseGlp_02_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コースグループマスタ登録（エクセル）.png");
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
				CourseGlpExcelEntryMain(0,0,TgtFilePath,SheetName);
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseGlp_00_Search.CourseGlpSearch(0, 0);
			}
		});
	}
	
	public static void CourseGlpExcelEntryMain(int x,int y,String TgtFilePath,String SheetName) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,850,800,"Corgi00コースグループマスタ登録（エクセル）　WM100_CourseGlp_02_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00コースグループマスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtCourseGlpRt = M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		Object[][] NeedCol = {
				 {(String)RtCourseGlpRt[M100_CourseGlpMSTRt.ColWhCd][3]			,1, 0}	//出荷倉庫CD
				,{(String)RtCourseGlpRt[M100_CourseGlpMSTRt.ColCourseGpCd][3]		,1, 1}	//コースグループCD
				,{(String)RtCourseGlpRt[M100_CourseGlpMSTRt.ColCourseGpName][3]	,1, 2}	//コースグループ名
				};
		
		JLabel LB_SheetList	= B100_FrameParts.JLabelSet(	10, 40,600,20,"以下のデータを登録しようとしています※データ内の重複はチェックしません",11,0);
		main_fm.add(LB_SheetList);
		
		String[] columnNames01 = new String[NeedCol.length+1];
		columnNames01[0] = "Fg";
		for(int i=0;i<NeedCol.length;i++) {columnNames01[i+1] = (String)NeedCol[i][0];}
		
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
		for(int i=0;i<NeedCol.length;i++) {
			if(0==(int)NeedCol[i][1]) {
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
			CourseGlpExcelEntry(0,0,TgtFilePath);
		}else {
			int[] ClmnType = new int[HeaderRead[0].length];
			for(int i=0;i<ClmnType.length;i++) {ClmnType[i]=1;}
			
			for(int i01=0;i01<NeedCol.length;i01++) {
				ClmnType[(int)NeedCol[i01][2]]=(int)NeedCol[i01][1];
			}
			Object[][] ExcelRead = B100_ExcelControl.ExcelRead(TgtFilePath,SheetName,ClmnType,true);
			Object[][] CheckOb = new Object[ExcelRead.length][NeedCol.length+1];
			
			if(0<ExcelRead.length&&ClmnType.length<=ExcelRead[0].length) {
				for(int i=0;i<ExcelRead.length;i++) {
					Object[] SetOb = new Object[NeedCol.length+1];
					CheckOb[i][0] = false;
					SetOb[ 0] = false;
					for(int i01=0;i01<NeedCol.length;i01++) {
						SetOb[i01+1] = ExcelRead[i][(int)NeedCol[i01][2]];
						CheckOb[i][i01+1]=ExcelRead[i][(int)NeedCol[i01][2]];
					}
					MainFmTableModel.addRow(SetOb);
				}
			}
			
			String[] TableCol = B100_TableControl.TableFieldNameRt(tb01);
			
			ArrayList<String> ErrMsg =ErrCheck(CheckOb,TableCol);
			
			if(null!=ErrMsg && 0<ErrMsg.size()) {
				ErrView(ErrMsg);
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CourseGlp_00_Search.CourseGlpSearch(0, 0);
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
					String[] TableCol = B100_TableControl.TableFieldNameRt(tb01);
					int RowCount = MainFmTableModel.getRowCount();
					int ColCount = MainFmTableModel.getColumnCount();
					Object[][] CheckOb = new Object[RowCount][TableCol.length];
					for(int i=0;i<RowCount;i++) {
						for(int i01=0;i01<TableCol.length;i01++) {
							CheckOb[i][i01] = ""+MainFmTableModel.getValueAt(i, i01);
						}
					}
					ArrayList<String> ErrMsg = ErrCheck(CheckOb,TableCol);
					
					if(null!=ErrMsg && 0<ErrMsg.size()&&0<RowCount) {
						ErrView(ErrMsg);
					}else {
						MstEntry(CheckOb,TableCol);
						//ファイルバックアップ
						B100_FolderCheck.FileBackUpNormal(TgtFilePath) ;
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();
		
						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CourseGlp_00_Search.CourseGlpSearch(0, 0);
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
				WM100_CourseGlp_00_Search.CourseGlpSearch(0, 0);
			}
		});
	}
	private static void MstEntry(Object[][] CheckOb,String[] TableCol){
		int ColWhCd			= 0;	//出荷倉庫CD
		int ColCourseGpCd	= 1;	//コースグループCD
		int ColCourseGpName	= 2;	//コースグループ名
		
		Object[][] RtCourseGlpMSTRt	= M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		for(int i=0;i<TableCol.length;i++) {
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColWhCd][3])) {						//出荷倉庫CD
				ColWhCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpCd][3])) {				//コースグループCD
				ColCourseGpCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpName][3])) {				//コースグループ名
				ColCourseGpName = i;
			}
		}
		int EntryCount	= 0;
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
			}
			String GetWhCd			= ""+CheckOb[i][ColWhCd];			//出荷倉庫CD
			String GetCourseGpCd	= ""+CheckOb[i][ColCourseGpCd];		//コースグループCD
			String GetCourseGpName	= ""+CheckOb[i][ColCourseGpName];	
			
			if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseGpName)) {
				
			}else {
				EntryCount	= EntryCount + 1;
			}
		}
		
		if(0<EntryCount) {
			String[] SetWhCd			= new String[EntryCount];	//出荷倉庫CD
			String[] SetCourseGpCd		= new String[EntryCount];	//コースグループCD
			String[] SetCourseGpName	= new String[EntryCount];	//コースグループ名
			
			String[] SetEntryDate		= new String[EntryCount];	//登録日
			String[] SetUpdateDate		= new String[EntryCount];	//更新日
			String[] SetEntryUser		= new String[EntryCount];	//登録者
			String[] SetUpdateUser		= new String[EntryCount];	//更新者
			
			EntryCount	= 0;
			String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
			
			for(int i=0;i<CheckOb.length;i++) {
				for(int i01=0;i01<CheckOb[i].length;i01++) {
					CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
				}
				String GetWhCd			= ""+CheckOb[i][ColWhCd];			//出荷倉庫CD
				String GetCourseGpCd	= ""+CheckOb[i][ColCourseGpCd];		//コースグループCD
				String GetCourseGpName	= ""+CheckOb[i][ColCourseGpName];	//コースグループ名
				
				if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseGpName)) {
					
				}else {
					SetWhCd[EntryCount]				= GetWhCd;			//出荷倉庫CD
					SetCourseGpCd[EntryCount]		= GetCourseGpCd;	//コースグループCD
					SetCourseGpName[EntryCount]		= GetCourseGpName;	//コースグループ名
					SetEntryDate[EntryCount]		= now_dtm;			//登録日
					SetUpdateDate[EntryCount]		= now_dtm;			//更新日
					SetEntryUser[EntryCount]		= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者
					SetUpdateUser[EntryCount]		= "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者
					
					EntryCount	= EntryCount + 1;
				}
			}
			
			String tgt_table = "KM0122_CourseGlpMST";
			String TgtDB = "NYANKO";
			int non_msg_fg = 1;
			
			Object[][] SetString = {
					  {"WhCd"			,"1"	,"1"	,"Key"	,SetWhCd}			//出発倉庫コード
					 ,{"CourseGpCd"		,"1"	,"1"	,"Key"	,SetCourseGpCd}		//コースグループコード
					 ,{"CourseGpName"	,"1"	,"1"	,""		,SetCourseGpName}	//コースグループ名
					 ,{"EntryDate"		,"1"	,"0"	,""		,SetEntryDate}		//登録日
					 ,{"UpdateDate"		,"1"	,"1"	,""		,SetUpdateDate}		//更新日
					 ,{"EntryUser"		,"1"	,"0"	,""		,SetEntryUser}		//登録者
					 ,{"UpdateUser"		,"1"	,"1"	,""		,SetUpdateUser}		//更新者
					};
			
			A100_InsertUpdateSQL.InsertUpdateSomeRecord(SetString,tgt_table,TgtDB,non_msg_fg);
			
		}
	}
	private static ArrayList<String> ErrCheck(Object[][] CheckOb,String[] TableCol){
		ArrayList<String> ErrMsg = new ArrayList<String>();
	
		int ColWhCd			= 0;	//出荷倉庫CD
		int ColCourseGpCd	= 1;	//コースグループCD
		int ColCourseGpName	= 2;	//コースグループ名
		
		Object[][] RtCourseGlpMSTRt	= M100_CourseGlpMSTRt.RtCourseGlpMSTRt();
		
		for(int i=0;i<TableCol.length;i++) {
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColWhCd][3])) {						//出荷倉庫CD
				ColWhCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpCd][3])) {				//コースグループCD
				ColCourseGpCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtCourseGlpMSTRt[M100_CourseGlpMSTRt.ColCourseGpName][3])) {				//コースグループ名
				ColCourseGpName = i;
			}
		}
		
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
			}
			String GetWhCd			= ""+CheckOb[i][ColWhCd];			//出荷倉庫CD
			String GetCourseGpCd	= ""+CheckOb[i][ColCourseGpCd];		//コースグループCD
			String GetCourseGpName	= ""+CheckOb[i][ColCourseGpName];	//コースグループ名
			
			int Row = i+1;
			
			if("".equals(GetWhCd)&&"".equals(GetCourseGpCd)&&"".equals(GetCourseGpName)) {
				
			}else {
				if("".equals(GetWhCd)) {
					ErrMsg.add(Row+"行目エラー:倉庫コードは必須です");
				}else {
					boolean UnHitFg = true;
					for(int i01=0;i01<B100_DefaultVariable.WhList[1].length;i01++) {
						if(B100_DefaultVariable.WhList[1][i01].equals(GetWhCd)) {
							UnHitFg = false;
							i01=B100_DefaultVariable.WhList[1].length+1;
						}
					}
					if(UnHitFg) {
						ErrMsg.add(Row+"行目エラー:倉庫コード("+GetWhCd+")はマスタに存在しません");
					}
				}
				if("".equals(GetCourseGpCd)) {
					ErrMsg.add(Row+"行目エラー:コースグループコードは必須です");
				}
				if("".equals(GetCourseGpName)) {
					ErrMsg.add(Row+"行目エラー:コースグループ名は必須です");
				}
			}
			
		}
		return ErrMsg;
	}
	
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\MstControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseGlpMst";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseGlpMst\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseGlpMst\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\CourseGlpMst\\Err";
		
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