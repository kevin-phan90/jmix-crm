package com.company.crm.model.invoice;

import com.company.crm.model.user.User;
import com.company.crm.model.user.role.UserManagementRole;
import io.jmix.security.model.EntityAttributePolicyAction;
import io.jmix.security.model.EntityPolicyAction;
import io.jmix.security.role.annotation.EntityAttributePolicy;
import io.jmix.security.role.annotation.EntityPolicy;
import io.jmix.security.role.annotation.ResourceRole;

@ResourceRole(name = "Invoice management", code = InvoiceManagementRole.CODE, scope = "API")
public interface InvoiceManagementRole {

    String CODE = "invoice-management";

    @EntityAttributePolicy(entityClass = Invoice.class, attributes = "*", action = EntityAttributePolicyAction.MODIFY)
    @EntityPolicy(entityClass = Invoice.class, actions = EntityPolicyAction.ALL)
    void invoice();
}
