
1- procedure with return array of object 
CallableStatement stmt = connNonLife.prepareCall("{call SPIRAL_NL_WS.GET_SPIRAL_DETAIL(?,?,?,?,?,?,?,?,?)}");



		stmt.setInt(1, spiralId);
		stmt.setString(2, lang);

		stmt.registerOutParameter(3, Types.INTEGER);
		stmt.registerOutParameter(4, Types.INTEGER);
		stmt.registerOutParameter(5, Types.INTEGER);
		stmt.registerOutParameter(6, Types.VARCHAR);
		stmt.registerOutParameter(7, Types.ARRAY, "SPIRAL_NL_WS.T_NONLIFE_PRODUCTS");
		stmt.registerOutParameter(8, Types.ARRAY, "SPIRAL_NL_WS.T_NONLIFE_OFFERS");
		stmt.registerOutParameter(9, Types.ARRAY, "SPIRAL_NL_WS.T_COVERS");
		
		ArrayList<NlProductsResponse> nLProductsData =  StructIntiation.ReturnOutArray(stmt.getObject(7),  NlProductsResponse.class);
		ArrayList<OffersDataResponse> offerDatumResponses =  StructIntiation.ReturnOutArray(stmt.getObject(8),  OffersDataResponse.class);
		ArrayList<OfferCoversResponse> offerCoversResponses =  StructIntiation.ReturnOutArray(stmt.getObject(9),  OfferCoversResponse.class);
		
		--------------------------------------------------------------------------------------------------------------------------------
		
	 1- procedure take object as paramter 
	         Connection connNonLife = new DelegatingOracleConnection(jdbcTemplateNonLife.getDataSource().getConnection());

            STRUCT structObj = StructIntiation.returnStruct(motor, "SPIRAL_NL_WS.R_MOTOR", connNonLife);

            connNonLife.setAutoCommit(false);
            CallableStatement stmt = connNonLife.prepareCall("{call SPIRAL_NL_WS.SAVE_MOTOR_OFFER(?,?,?, ?)}");
            stmt.setInt(1, spiralId);
            stmt.setObject(2, structObj, OracleTypes.STRUCT);
            stmt.registerOutParameter(3, Types.VARCHAR);
            stmt.registerOutParameter(4, Types.VARCHAR);
            stmt.execute();
			
			
			---------------------------------------------------------------------------------------------------------------------------------
		2- procedure take array of object as paramter
		
		
		

		CallableStatement stmt = connLife.prepareCall("{call SPIRAL_NL_WS.CREATE_SPIRAL(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
		Object[] arrayOfRecordsMotors = StructIntiation.returnArray(motors);

		ARRAY oracleArrayMotors =
				new ARRAY( ArrayDescriptor.createDescriptor("SPIRAL_NL_WS.T_MOTORS", connLife), connLife, arrayOfRecordsMotors);
				
				
		stmt.setArray(11, oracleArrayMotors);
		
		
		------------------------------------------------------------------------------------  
		3- return with two array and the array number two will be in array number one
		
		stmt.registerOutParameter(3, Types.ARRAY, "SPIRAL_NL_WS.T_MOTORS");
            stmt.registerOutParameter(4, Types.ARRAY, "SPIRAL_NL_WS.T_LOB");
            stmt.execute();
            ArrayList<MasterMotorOffers> motors = StructIntiation.ReturnOutArray(stmt.getObject(3), MasterMotorOffers.class);
            ArrayList<LineOfBussiness> lobs = StructIntiation.ReturnOutArray(stmt.getObject(4), LineOfBussiness.class);
			for (MasterMotorOffers data : motors) {
                data.setLinesOfBussiness((ArrayList<LineOfBussiness>) lobs.stream().filter(motor -> motor.getMotorId().equals(data.getMotorId())).collect(Collectors.toList()));


            }