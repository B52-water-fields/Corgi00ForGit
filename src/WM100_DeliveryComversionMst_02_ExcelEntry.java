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

public class WM100_DeliveryComversionMst_02_ExcelEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void DeliveryComversionMstExcelEntry(int x,int y,String TgtFilePath) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,600,200,"Corgi00届先変換マスタ登録（エクセル）　WM100_DeliveryComversionMst_02_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00届先変換マスタ登録（エクセル）.png");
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
				DeliveryComversionMstExcelEntryMain(0,0,TgtFilePath,SheetName);
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_DeliveryComversionMst_00_Serarch.DeliveryComversionMstSerarch(0, 0);
			}
		});
	}
	
	public static void DeliveryComversionMstExcelEntryMain(int x,int y,String TgtFilePath,String SheetName) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,850,800,"Corgi00届先変換マスタ登録（エクセル）　WM100_DeliveryComversionMst_02_ExcelEntry","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00届先変換マスタ登録（エクセル）.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtDeliveryComversionMstRt = M100_DeliveryComversionMstRt.RtDeliveryComversionMstRt();
		
		Object[][] NeedCol = {
				 {(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColClGpCD][3]					,1, 0}	//荷主グループCD
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCL_DECD][3]				,1, 1}	//荷主届先CD
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDECD][3]					,1, 2}	//届先CD
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDepartmentCd][3]			,1, 3}	//届先部署CD
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColSetName][3]				,1, 4}	//送り状登録名
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom01][3]					,1, 5}	//コメント01
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom02][3]					,1, 6}	//コメント02
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom03][3]					,1, 7}	//コメント03
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom04][3]					,1, 8}	//コメント04
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom05][3]					,1, 9}	//コメント05
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDelFg][3]					,0,10}	//削除区分
				,{(String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColMstPriorityFirstFg][3]	,0,11}	//届先マスタ優先フラグ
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
		for(int i=1;i<NeedCol.length;i++) {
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
			DeliveryComversionMstExcelEntry(0,0,TgtFilePath);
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
				WM100_DeliveryComversionMst_00_Serarch.DeliveryComversionMstSerarch(0, 0);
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
						WM100_DeliveryComversionMst_00_Serarch.DeliveryComversionMstSerarch(0, 0);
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
				WM100_DeliveryComversionMst_00_Serarch.DeliveryComversionMstSerarch(0, 0);
			}
		});
	}
	private static void MstEntry(Object[][] CheckOb,String[] TableCol){
		
		int ColClGpCD				= (int) 1;	//荷主グループCD
		int ColCL_DECD				= (int) 2;	//荷主届先CD
		int ColDECD					= (int) 3;	//届先CD
		int ColDepartmentCd			= (int) 4;	//届先部署CD
		int ColSetName				= (int) 5;	//送り状登録名
		int ColCom01				= (int) 6;	//コメント01
		int ColCom02				= (int) 7;	//コメント02
		int ColCom03				= (int) 8;	//コメント03
		int ColCom04				= (int) 9;	//コメント04
		int ColCom05				= (int)10;	//コメント05
		int ColDelFg				= (int)11;	//削除区分
		int ColMstPriorityFirstFg	= (int)12;	//届先マスタ優先フラグ
		
		Object[][] RtDeliveryComversionMstRt = M100_DeliveryComversionMstRt.RtDeliveryComversionMstRt();
		
		for(int i=0;i<TableCol.length;i++) {
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColClGpCD][3])) {						//荷主グループCD
					ColClGpCD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCL_DECD][3])) {						//荷主届先CD
					ColCL_DECD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDECD][3])) {							//届先CD
					ColDECD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDepartmentCd][3])) {				//届先部署CD
					ColDepartmentCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColSetName][3])) {						//送り状登録名
					ColSetName = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom01][3])) {						//コメント01
					ColCom01 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom02][3])) {						//コメント02
					ColCom02 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom03][3])) {						//コメント03
					ColCom03 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom04][3])) {						//コメント04
					ColCom04 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom05][3])) {						//コメント05
					ColCom05 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDelFg][3])) {						//削除区分
					ColDelFg = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColMstPriorityFirstFg][3])) {			//届先マスタ優先フラグ
					ColMstPriorityFirstFg = i;
			}
		}
		int EntryCount = 0;
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
			}
			String GetClGpCD				= ""+CheckOb[i][ColClGpCD];				//荷主グループCD
			String GetCL_DECD				= ""+CheckOb[i][ColCL_DECD];			//荷主届先CD
			String GetDECD					= ""+CheckOb[i][ColDECD];				//届先CD
			String GetDepartmentCd			= ""+CheckOb[i][ColDepartmentCd];		//届先部署CD
			String GetSetName				= ""+CheckOb[i][ColSetName];			//送り状登録名
			String GetCom01					= ""+CheckOb[i][ColCom01];				//コメント01
			String GetCom02					= ""+CheckOb[i][ColCom02];				//コメント02
			String GetCom03					= ""+CheckOb[i][ColCom03];				//コメント03
			String GetCom04					= ""+CheckOb[i][ColCom04];				//コメント04
			String GetCom05					= ""+CheckOb[i][ColCom05];				//コメント05
			String GetDelFg					= ""+CheckOb[i][ColDelFg];				//削除区分
			String GetMstPriorityFirstFg	= ""+CheckOb[i][ColMstPriorityFirstFg];	//届先マスタ優先フラグ
			if("".equals(GetClGpCD)
					&&"".equals(GetCL_DECD)
					&&"".equals(GetDECD)
					&&"".equals(GetDepartmentCd)
					) {
			}else {
				EntryCount = EntryCount+1;
			}
		}
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		String[][] SetString = {
				{"ClGpCD"				,"1","1"}	//荷主グループコード
				,{"CL_DECD"				,"1","1"}	//荷主届け先コード
				,{"DECD"				,"1","1"}	//届け先コード
				,{"DepartmentCd"		,"1","1"}	//部署CD
				,{"SetName"				,"1","1"}	//送り状登録名
				,{"Com01"				,"1","1"}	//コメント01
				,{"Com02"				,"1","1"}	//コメント02
				,{"Com03"				,"1","1"}	//コメント03
				,{"Com04"				,"1","1"}	//コメント04
				,{"Com05"				,"1","1"}	//コメント05
				,{"EntryDate"			,"1","0"}	//データ登録日時
				,{"UpdateDate"			,"1","1"}	//データ更新日時
				,{"EntryUser"			,"1","0"}	//登録者コード
				,{"UpdateUser"			,"1","1"}	//更新者コード
				,{"DelFg"				,"1","1"}	//削除区分
				,{"MstPriorityFirstFg"	,"1","1"}	//届先マスタ優先フラグ
				};
		
		String tgt_table = "KM0041_DELIVERY_COMVERSIONMST";
		String[][] field_name = SetString;
		String[][] entry_data = new String[EntryCount][SetString.length];
		String[] judg_field = new String[2];
		String[][] judg_data = new String[EntryCount][2];
		String TgtDB = "NYANKO";
		int non_msg_fg = 0;
		
		judg_field[0] = "ClGpCD";	//荷主グループコード
		judg_field[1] = "CL_DECD";	//荷主届け先コード
		
		
		EntryCount = 0;
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
			}
			String GetClGpCD				= ""+CheckOb[i][ColClGpCD];				//荷主グループCD
			String GetCL_DECD				= ""+CheckOb[i][ColCL_DECD];			//荷主届先CD
			String GetDECD					= ""+CheckOb[i][ColDECD];				//届先CD
			String GetDepartmentCd			= ""+CheckOb[i][ColDepartmentCd];		//届先部署CD
			String GetSetName				= ""+CheckOb[i][ColSetName];			//送り状登録名
			String GetCom01					= ""+CheckOb[i][ColCom01];				//コメント01
			String GetCom02					= ""+CheckOb[i][ColCom02];				//コメント02
			String GetCom03					= ""+CheckOb[i][ColCom03];				//コメント03
			String GetCom04					= ""+CheckOb[i][ColCom04];				//コメント04
			String GetCom05					= ""+CheckOb[i][ColCom05];				//コメント05
			String GetDelFg					= ""+CheckOb[i][ColDelFg];				//削除区分
			String GetMstPriorityFirstFg	= ""+CheckOb[i][ColMstPriorityFirstFg];	//届先マスタ優先フラグ
			
			GetDelFg				= B100_TextControl.num_only_String02(GetDelFg);						//削除区分
			GetMstPriorityFirstFg	= B100_TextControl.num_only_String02(GetMstPriorityFirstFg);		//届先マスタ優先フラグ
			
			if("".equals(GetDelFg				)) {GetDelFg 				= "0";}
			if("".equals(GetMstPriorityFirstFg	)) {GetMstPriorityFirstFg 	= "0";}
			
			float WFT = (float)0;
			WFT = Float.parseFloat(GetDelFg);
			GetDelFg = ""+(int)WFT;
			
			WFT = Float.parseFloat(GetDelFg);
			GetMstPriorityFirstFg = ""+(int)WFT;
			
			
			if("".equals(GetClGpCD)
					&&"".equals(GetCL_DECD)
					&&"".equals(GetDECD)
					&&"".equals(GetDepartmentCd)
					) {
			}else {
				judg_data[EntryCount][0] = GetClGpCD;	//荷主グループコード
				judg_data[EntryCount][1] = GetCL_DECD;	//荷主届け先コード
				
				entry_data[EntryCount][ 0] = GetClGpCD;			//荷主グループコード
				entry_data[EntryCount][ 1] = GetCL_DECD;		//荷主届け先コード
				entry_data[EntryCount][ 2] = GetDECD;			//届け先コード
				entry_data[EntryCount][ 3] = GetDepartmentCd;	//部署CD
				entry_data[EntryCount][ 4] = GetSetName;		//送り状登録名
				entry_data[EntryCount][ 5] = GetCom01;			//コメント01
				entry_data[EntryCount][ 6] = GetCom02;			//コメント02
				entry_data[EntryCount][ 7] = GetCom03;			//コメント03
				entry_data[EntryCount][ 8] = GetCom04;			//コメント04
				entry_data[EntryCount][ 9] = GetCom05;			//コメント05
				entry_data[EntryCount][10] = now_dtm;			//データ登録日時
				entry_data[EntryCount][11] = now_dtm;			//データ更新日時
				entry_data[EntryCount][12] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//登録者コード
				entry_data[EntryCount][13] = "(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName;	//更新者コード
				entry_data[EntryCount][14] = GetDelFg;	//削除区分
				entry_data[EntryCount][15] = GetMstPriorityFirstFg;	//届先マスタ優先フラグ
				
				EntryCount = EntryCount+1;
			}
		}
		if(0<EntryCount) {
			A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
		}
	}
	
	
	private static ArrayList<String> ErrCheck(Object[][] CheckOb,String[] TableCol){
		ArrayList<String> ErrMsg = new ArrayList<String>();
		
		int ColClGpCD				= (int) 1;	//荷主グループCD
		int ColCL_DECD				= (int) 2;	//荷主届先CD
		int ColDECD					= (int) 3;	//届先CD
		int ColDepartmentCd			= (int) 4;	//届先部署CD
		int ColSetName				= (int) 5;	//送り状登録名
		int ColCom01				= (int) 6;	//コメント01
		int ColCom02				= (int) 7;	//コメント02
		int ColCom03				= (int) 8;	//コメント03
		int ColCom04				= (int) 9;	//コメント04
		int ColCom05				= (int)10;	//コメント05
		int ColDelFg				= (int)11;	//削除区分
		int ColMstPriorityFirstFg	= (int)12;	//届先マスタ優先フラグ
		
		Object[][] RtDeliveryComversionMstRt = M100_DeliveryComversionMstRt.RtDeliveryComversionMstRt();
		
		for(int i=0;i<TableCol.length;i++) {
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColClGpCD][3])) {						//荷主グループCD
					ColClGpCD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCL_DECD][3])) {						//荷主届先CD
					ColCL_DECD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDECD][3])) {							//届先CD
					ColDECD = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDepartmentCd][3])) {				//届先部署CD
					ColDepartmentCd = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColSetName][3])) {						//送り状登録名
					ColSetName = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom01][3])) {						//コメント01
					ColCom01 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom02][3])) {						//コメント02
					ColCom02 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom03][3])) {						//コメント03
					ColCom03 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom04][3])) {						//コメント04
					ColCom04 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColCom05][3])) {						//コメント05
					ColCom05 = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColDelFg][3])) {						//削除区分
					ColDelFg = i;
			}
			if((""+TableCol[i]) .equals((String)RtDeliveryComversionMstRt[M100_DeliveryComversionMstRt.ColMstPriorityFirstFg][3])) {			//届先マスタ優先フラグ
					ColMstPriorityFirstFg = i;
			}
		}
		
		//届先マスタ取得
		ArrayList<String> SearchDECD 			= new ArrayList<String>();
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
		
		for(int i=0;i<CheckOb.length;i++) {
			String WST = B100_TextControl.Trim(""+CheckOb[i][ColDECD]);
			if(!"".equals(WST)) {
				SearchDECD.add(WST);
			}
		}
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
		
		for(int i=0;i<CheckOb.length;i++) {
			for(int i01=0;i01<CheckOb[i].length;i01++) {
				CheckOb[i][i01] = B100_TextControl.Trim(""+CheckOb[i][i01]);
			}
			String GetClGpCD				= ""+CheckOb[i][ColClGpCD];				//荷主グループCD
			String GetCL_DECD				= ""+CheckOb[i][ColCL_DECD];			//荷主届先CD
			String GetDECD					= ""+CheckOb[i][ColDECD];				//届先CD
			String GetDepartmentCd			= ""+CheckOb[i][ColDepartmentCd];		//届先部署CD
			String GetSetName				= ""+CheckOb[i][ColSetName];			//送り状登録名
			String GetCom01					= ""+CheckOb[i][ColCom01];				//コメント01
			String GetCom02					= ""+CheckOb[i][ColCom02];				//コメント02
			String GetCom03					= ""+CheckOb[i][ColCom03];				//コメント03
			String GetCom04					= ""+CheckOb[i][ColCom04];				//コメント04
			String GetCom05					= ""+CheckOb[i][ColCom05];				//コメント05
			String GetDelFg					= ""+CheckOb[i][ColDelFg];				//削除区分
			String GetMstPriorityFirstFg	= ""+CheckOb[i][ColMstPriorityFirstFg];	//届先マスタ優先フラグ
			
			GetDelFg				= B100_TextControl.num_only_String02(GetDelFg);					//削除区分
			GetMstPriorityFirstFg	= B100_TextControl.num_only_String02(GetMstPriorityFirstFg);		//届先マスタ優先フラグ
			
			if("".equals(GetDelFg				)) {GetDelFg 				= "0";}
			if("".equals(GetMstPriorityFirstFg	)) {GetMstPriorityFirstFg 	= "0";}
			
			float WFT = (float)0;
			WFT = Float.parseFloat(GetDelFg);
			GetDelFg = ""+(int)WFT;
			
			WFT = Float.parseFloat(GetDelFg);
			GetMstPriorityFirstFg = ""+(int)WFT;
			
			if("".equals(GetClGpCD)
					&&"".equals(GetCL_DECD)
					&&"".equals(GetDECD)
					&&"".equals(GetDepartmentCd)
					) {
			}else {
				if(!A00000_Main.ClGp.equals(GetClGpCD)) {
					int wint = i+1;
					ErrMsg.add(wint+"行目エラー：("+GetClGpCD+")は現在作業中の荷主グループコードではありません別荷主の設定を投入しようとしていませんか？("+A00000_Main.ClGp+")を設定してください。");
				}
				boolean UnHitFg = true;
				for(int i01=0;i01<DeliveryMstRt.length;i01++) {
					if(GetDECD.equals(""+DeliveryMstRt[i01][M100_DeliveryMstRt.ColDECD]) 
							&& GetDepartmentCd.equals(""+DeliveryMstRt[i01][M100_DeliveryMstRt.ColDepartmentCd]) 
							) {
						UnHitFg = false;
					}
				}
				if(UnHitFg) {
					int wint = i+1;
					ErrMsg.add(wint+"行目エラー：(届先："+GetDECD+"　部署："+GetDepartmentCd+")は届先マスタに存在しません");
				}
				if("".equals(GetCL_DECD)) {
					int wint = i+1;
					ErrMsg.add(wint+"行目エラー：荷主届け先コードは必須です");
				}
				
				
				UnHitFg = true;
				for(int i01=0;i01<B100_DefaultVariable.DelList[1].length;i01++) {
					if(GetDelFg.equals(B100_DefaultVariable.DelList[1][i01])) {
						UnHitFg = false;
					}
				}
				if(UnHitFg) {
					int wint = i+1;
					ErrMsg.add(wint+"行目エラー：削除区分：("+GetDelFg+")は区分として正しくありません");
				}
				
				
				UnHitFg = true;
				for(int i01=0;i01<B100_DefaultVariable.MstPriorityFirstFg[1].length;i01++) {
					if(GetMstPriorityFirstFg.equals(B100_DefaultVariable.MstPriorityFirstFg[1][i01])) {
						UnHitFg = false;
					}
				}
				if(UnHitFg) {
					int wint = i+1;
					ErrMsg.add(wint+"行目エラー：マスタ優先区分：("+GetMstPriorityFirstFg+")は区分として正しくありません");
				}
			}
		}
		return ErrMsg;
	}
	private static void ErrView(ArrayList<String>ErrMsg) {
		//必要フォルダを生成する
		String FLD_PATH = A00000_Main.MainFLD+"\\MstControl";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\DeliveryComversionMst";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\DeliveryComversionMst\\Err";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\DeliveryComversionMst\\BK";
		B100_FolderCheck.FLD_CHECK(FLD_PATH);
		
		//ファイルに出力
		
		String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
		
		FLD_PATH = A00000_Main.MainFLD+"\\MstControl\\DeliveryComversionMst\\Err";
		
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