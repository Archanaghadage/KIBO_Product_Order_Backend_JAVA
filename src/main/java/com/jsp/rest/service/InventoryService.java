package com.jsp.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.common.ApiException;
import com.kibocommerce.sdk.inventory.api.InventoryAllocationApi;
import com.kibocommerce.sdk.inventory.api.InventoryJobApi;
import com.kibocommerce.sdk.inventory.api.ModifyInventoryApi;
import com.kibocommerce.sdk.inventory.models.AdjustRequest;
import com.kibocommerce.sdk.inventory.models.AllocateInventoryRequest;
import com.kibocommerce.sdk.inventory.models.BaseResponse;
import com.kibocommerce.sdk.inventory.models.JobIDResponse;
import com.kibocommerce.sdk.inventory.models.JobQueueResponse;

@Service
public class InventoryService {

	@Autowired
	private KiboConfig config;

	// To get the Job ID
	public JobQueueResponse createInventory(int tenantId, AllocateInventoryRequest allocateInv) throws ApiException {
		InventoryAllocationApi api = InventoryAllocationApi.builder().withConfig(config.getConfiguration()).build();
		JobQueueResponse inv = api.allocateInventory(tenantId, allocateInv);
		System.out.println(inv);
		return inv;
	}

	// Once the Job id is available then Find the Job Status
	public JobQueueResponse getJob(long jobId, int tenantId) throws ApiException {
		InventoryJobApi api = InventoryJobApi.builder().withConfig(config.getConfiguration()).build();
		return api.getJob(tenantId, jobId);
	}

	// Deallocate Inventory
	public BaseResponse deallocateInventory(int tenantId, AllocateInventoryRequest allocateInventory)
			throws ApiException {
		InventoryAllocationApi api = InventoryAllocationApi.builder().withConfig(config.getConfiguration()).build();
		return api.deallocateInventory(tenantId, allocateInventory);
	}

	// Fulfill Inventory
	public BaseResponse fulfillInventory(int tenantId, AllocateInventoryRequest request) throws ApiException {
		InventoryAllocationApi api = InventoryAllocationApi.builder().withConfig(config.getConfiguration()).build();
		return api.fulfillInventory(tenantId, request);
	}
	
	//Main inventory Allocation
	public JobIDResponse adjust(Integer xVolTenant, AdjustRequest adjustRequest) throws ApiException {
		 ModifyInventoryApi api    = ModifyInventoryApi.builder().withConfig(config.getConfiguration()).build();
	     return  api.adjust(xVolTenant, adjustRequest);
	    }
	

}
